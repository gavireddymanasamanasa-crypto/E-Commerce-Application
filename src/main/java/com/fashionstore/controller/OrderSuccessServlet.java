
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.fashionstore.model.User;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/fashion_factory";
    private static final String USER = "root";
    private static final String PASSWORD = "manasa";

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

        int orderId;

        try {
            orderId = Integer.parseInt(request.getParameter("orderId"));
        } catch (Exception e) {
            response.sendError(400, "Invalid Order ID");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD)) {

                String sql = "SELECT * FROM orders WHERE order_id=? AND user_id=?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, orderId);
                    ps.setInt(2, user.getUserId());

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            response.sendError(404, "Order not found");
                            return;
                        }

                        request.setAttribute("orderId",
                                rs.getInt("order_id"));
                        request.setAttribute("orderDate",
                                rs.getTimestamp("order_date"));
                        request.setAttribute("orderStatus",
                                rs.getString("order_status"));
                        request.setAttribute("paymentMethod",
                                rs.getString("payment_method"));
                        request.setAttribute("paymentStatus",
                                rs.getString("payment_status"));
                        request.setAttribute("totalAmount",
                                rs.getBigDecimal("total_amount"));
                        request.setAttribute("deliveryAddress",
                                rs.getString("address"));
                    }
                }

                List<Map<String, Object>> items = new ArrayList<>();

                double subtotal = 0;
                int quantity = 0;

                String itemSql =
                    "SELECT oi.product_name, oi.size, oi.quantity, " +
                    "oi.price, oi.subtotal, p.image_url " +
                    "FROM order_items oi " +
                    "LEFT JOIN products p ON oi.product_id=p.product_id " +
                    "WHERE oi.order_id=?";

                try (PreparedStatement ps = con.prepareStatement(itemSql)) {

                    ps.setInt(1, orderId);

                    try (ResultSet rs = ps.executeQuery()) {

                        while (rs.next()) {

                            Map<String, Object> item = new HashMap<>();

                            item.put("productName", rs.getString("product_name"));
                            item.put("size", rs.getString("size"));
                            item.put("quantity", rs.getInt("quantity"));
                            item.put("price", rs.getBigDecimal("price"));
                            item.put("subtotal", rs.getBigDecimal("subtotal"));
                            item.put("image", rs.getString("image_url"));

                            subtotal += rs.getBigDecimal("subtotal").doubleValue();
                            quantity += rs.getInt("quantity");

                            items.add(item);
                        }
                    }
                }

                java.math.BigDecimal total =
                    (java.math.BigDecimal) request.getAttribute("totalAmount");

                double delivery = Math.max(0, total.doubleValue() - subtotal);

                request.setAttribute("orderItems", items);
                request.setAttribute("itemSubtotal", subtotal);
                request.setAttribute("totalQuantity", quantity);
                request.setAttribute("deliveryCharges", delivery);
                request.setAttribute("customerName", user.getName());
                request.setAttribute("customerEmail", user.getEmail());

                request.getRequestDispatcher(
                    "/WEB-INF/views/order-success.jsp"
                ).forward(request, response);
            }

        } catch (Exception e) {
            throw new ServletException("Unable to display order details", e);
        }
    }
}
