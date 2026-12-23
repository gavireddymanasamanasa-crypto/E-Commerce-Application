
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.daoimpl.CartItemDAOImpl;
import com.fashionstore.daoimpl.ProductVariantDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.model.User;
import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartItemDAO cartItemDAO;
    private ProductVariantDAO variantDAO;

    @Override
    public void init() throws ServletException {
        cartItemDAO = new CartItemDAOImpl();
        variantDAO = new ProductVariantDAOImpl();
    }

    // Display Checkout Page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            User user = (User) session.getAttribute("user");

            int cartId = getCartId(user.getUserId());

            List<CartItem> cartItems =
                    cartItemDAO.getCartItemsByCartId(cartId);

            if (cartItems == null || cartItems.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            double cartTotal = 0;
            int totalItems = 0;

            for (CartItem item : cartItems) {
                cartTotal += item.getTotalPrice();
                totalItems += item.getQuantity();
            }

            request.setAttribute("cartItems", cartItems);
            request.setAttribute("cartTotal", cartTotal);
            request.setAttribute("totalItems", totalItems);

            request.getRequestDispatcher(
                    "/WEB-INF/views/checkout.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load checkout page", e);
        }
    }

    // Place Order
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        String address = request.getParameter("address");
        String paymentMethod = request.getParameter("paymentMethod");

        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("errorMessage",
                    "Please enter your delivery address.");
            doGet(request, response);
            return;
        }

        if (paymentMethod == null ||
                !(paymentMethod.equals("COD") ||
                  paymentMethod.equals("UPI") ||
                  paymentMethod.equals("CARD"))) {

            request.setAttribute("errorMessage",
                    "Please select a valid payment method.");
            doGet(request, response);
            return;
        }

        Connection con = null;

        try {
            int cartId = getCartId(user.getUserId());

            List<CartItem> cartItems =
                    cartItemDAO.getCartItemsByCartId(cartId);

            if (cartItems == null || cartItems.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            double cartTotal = 0;

            for (CartItem item : cartItems) {
                cartTotal += item.getTotalPrice();
            }

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Insert Order
            String orderQuery =
                    "INSERT INTO orders "
                    + "(user_id, total_amount, address, order_status, "
                    + "payment_method, payment_status) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            int orderId;

            try (PreparedStatement ps = con.prepareStatement(
                    orderQuery, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, user.getUserId());
                ps.setDouble(2, cartTotal);
                ps.setString(3, address.trim());
                ps.setString(4, "PLACED");
                ps.setString(5, paymentMethod);
                ps.setString(6, "PENDING");

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("Order ID was not generated.");
                    }
                    orderId = rs.getInt(1);
                }
            }

            // Insert Order Items and Reduce Stock
            String itemQuery =
                    "INSERT INTO order_items "
                    + "(order_id, product_id, variant_id, product_name, "
                    + "size, quantity, price, subtotal) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            String stockQuery =
                    "UPDATE product_variants "
                    + "SET stock = stock - ? "
                    + "WHERE variant_id = ? AND stock >= ?";

            try (PreparedStatement itemPS =
                         con.prepareStatement(itemQuery);
                 PreparedStatement stockPS =
                         con.prepareStatement(stockQuery)) {

                for (CartItem item : cartItems) {

                    ProductVariant variant =
                            variantDAO.getVariantById(item.getVariantId());

                    if (variant == null) {
                        throw new SQLException(
                                "Product variant not found.");
                    }

                    int quantity = item.getQuantity();

                    itemPS.setInt(1, orderId);
                    itemPS.setInt(2, variant.getProductId());
                    itemPS.setInt(3, item.getVariantId());
                    itemPS.setString(4, item.getProductName());
                    itemPS.setString(5, item.getSize());
                    itemPS.setInt(6, quantity);
                    itemPS.setDouble(7, item.getPrice());
                    itemPS.setDouble(8, item.getTotalPrice());

                    itemPS.executeUpdate();

                    stockPS.setInt(1, quantity);
                    stockPS.setInt(2, item.getVariantId());
                    stockPS.setInt(3, quantity);

                    if (stockPS.executeUpdate() == 0) {
                        throw new SQLException(
                                "Insufficient stock for "
                                + item.getProductName());
                    }
                }
            }

            // Commit Order
            con.commit();

            // Clear Cart after successful order
            cartItemDAO.clearCart(cartId);

            response.sendRedirect(
            	    request.getContextPath()
            	    + "/order-success?orderId=" + orderId);

        } catch (Exception e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
            }

            throw new ServletException("Checkout failed", e);

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    log("Error closing checkout connection", e);
                }
            }
        }
    }

    // Retrieve Cart ID
    private int getCartId(int userId) throws SQLException {

        String query = "SELECT cart_id FROM carts WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cart_id");
                }
            }
        }

        throw new SQLException("Cart not found for this user.");
    }
}
