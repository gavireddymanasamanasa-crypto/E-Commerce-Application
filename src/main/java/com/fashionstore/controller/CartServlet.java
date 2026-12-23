
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final CartItemDAO cartItemDAO = new CartItemDAOImpl();
    private final ProductVariantDAO variantDAO = new ProductVariantDAOImpl();

    // Get or create cart for logged-in user
    private int getCartId(int userId) throws SQLException {

        String selectQuery =
                "SELECT cart_id FROM carts WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(selectQuery)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cart_id");
                }
            }
        }

        String insertQuery =
                "INSERT INTO carts (user_id) VALUES (?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     insertQuery,
                     PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Unable to create cart");
    }

    // Display cart
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {

            int cartId = getCartId(user.getUserId());

            List<CartItem> cartItems =
                    cartItemDAO.getCartItemsByCartId(cartId);

            int totalItems =
                    cartItemDAO.getTotalItems(cartId);

            double cartTotal =
                    cartItemDAO.getCartTotal(cartId);

            request.setAttribute("cartItems", cartItems);
            request.setAttribute("totalItems", totalItems);
            request.setAttribute("cartTotal", cartTotal);

            request.getRequestDispatcher(
                    "/WEB-INF/views/cart.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load cart", e);
        }
    }

    // Add, update, remove and clear cart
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

        String action = request.getParameter("action");

        if (action == null || action.trim().isEmpty()) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Cart action is required");
            return;
        }

        try {

            int cartId = getCartId(user.getUserId());

            switch (action) {

                // ADD TO CART
                case "add": {

                    int productId = Integer.parseInt(
                            request.getParameter("productId"));

                    int variantId = Integer.parseInt(
                            request.getParameter("variantId"));

                    int quantity = Integer.parseInt(
                            request.getParameter("quantity"));

                    if (productId <= 0 || variantId <= 0 || quantity <= 0) {
                        response.sendError(
                                HttpServletResponse.SC_BAD_REQUEST,
                                "Invalid product, variant or quantity");
                        return;
                    }

                    // Retrieve selected variant from database
                    ProductVariant variant =
                            variantDAO.getVariantById(variantId);

                    if (variant == null ||
                            variant.getProductId() != productId) {

                        response.sendError(
                                HttpServletResponse.SC_BAD_REQUEST,
                                "Invalid product variant");
                        return;
                    }

                    // Check available stock
                    if (variant.getStock() <= 0) {
                        response.sendError(
                                HttpServletResponse.SC_BAD_REQUEST,
                                "This size is currently out of stock");
                        return;
                    }

                    if (quantity > variant.getStock()) {
                        response.sendError(
                                HttpServletResponse.SC_BAD_REQUEST,
                                "Requested quantity exceeds available stock");
                        return;
                    }

                    // Check whether this variant already exists in cart
                    CartItem existingItem =
                            cartItemDAO.getCartItemByCartAndVariant(
                                    cartId, variantId);

                    if (existingItem != null) {

                        int newQuantity =
                                existingItem.getQuantity() + quantity;

                        if (newQuantity > variant.getStock()) {
                            response.sendError(
                                    HttpServletResponse.SC_BAD_REQUEST,
                                    "Total cart quantity exceeds available stock");
                            return;
                        }

                        cartItemDAO.updateQuantity(
                                existingItem.getCartItemId(),
                                newQuantity);

                    } else {

                        CartItem cartItem = new CartItem();

                        cartItem.setCartId(cartId);
                        cartItem.setVariantId(variantId);
                        cartItem.setQuantity(quantity);

                        boolean added =
                                cartItemDAO.addCartItem(cartItem);

                        if (!added) {
                            throw new SQLException(
                                    "Unable to add product to cart");
                        }
                    }

                    // Return to the same Product Details page
                 // Open the Cart page after adding the product
                    response.sendRedirect(
                            request.getContextPath() + "/cart");

                    return;
                }

                // UPDATE QUANTITY
                case "update": {

                    int cartItemId = Integer.parseInt(
                            request.getParameter("cartItemId"));

                    int quantity = Integer.parseInt(
                            request.getParameter("quantity"));

                    if (quantity <= 0) {
                        cartItemDAO.removeCartItem(cartItemId);
                    } else {
                        cartItemDAO.updateQuantity(
                                cartItemId, quantity);
                    }

                    break;
                }

                // INCREASE QUANTITY
                case "increase": {

                    int cartItemId = Integer.parseInt(
                            request.getParameter("cartItemId"));

                    cartItemDAO.increaseQuantity(cartItemId, 1);

                    break;
                }

                // DECREASE QUANTITY
                case "decrease": {

                    int cartItemId = Integer.parseInt(
                            request.getParameter("cartItemId"));

                    CartItem item =
                            cartItemDAO.getCartItemById(cartItemId);

                    if (item != null) {

                        if (item.getQuantity() <= 1) {
                            cartItemDAO.removeCartItem(cartItemId);
                        } else {
                            cartItemDAO.decreaseQuantity(
                                    cartItemId, 1);
                        }
                    }

                    break;
                }

                // REMOVE ITEM
                case "remove": {

                    int cartItemId = Integer.parseInt(
                            request.getParameter("cartItemId"));

                    cartItemDAO.removeCartItem(cartItemId);

                    break;
                }

                // CLEAR CART
                case "clear": {

                    cartItemDAO.clearCart(cartId);

                    break;
                }

                default:

                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Invalid cart action");

                    return;
            }

            response.sendRedirect(
                    request.getContextPath() + "/cart");

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid cart item ID, variant ID or quantity");

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to process cart", e);
        }
    }
}
