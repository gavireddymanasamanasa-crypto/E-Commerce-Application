
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashionstore.model.User;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check customer login
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        int userId = user.getUserId();

        String orderIdValue = request.getParameter("orderId");

        if (orderIdValue == null || !orderIdValue.matches("\\d+")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid order ID.");
            return;
        }

        int orderId = Integer.parseInt(orderIdValue);

        String orderSql =
            "SELECT order_id, user_id, total_amount, address, " +
            "order_status, payment_method, payment_status, order_date " +
            "FROM orders WHERE order_id = ? AND user_id = ?";

        String itemsSql =
            "SELECT oi.order_item_id, oi.product_id, oi.product_name, " +
            "oi.size, oi.quantity, oi.price, oi.subtotal, p.image_url " +
            "FROM order_items oi " +
            "LEFT JOIN products p ON oi.product_id = p.product_id " +
            "WHERE oi.order_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                throw new ServletException("Database connection failed.");
            }

            Order order = null;

            // Retrieve the customer's selected order
            try (PreparedStatement ps = connection.prepareStatement(orderSql)) {

                ps.setInt(1, orderId);
                ps.setInt(2, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        order = new Order();

                        order.setOrderId(rs.getInt("order_id"));
                        order.setUserId(rs.getInt("user_id"));
                        order.setTotalAmount(rs.getDouble("total_amount"));
                        order.setAddress(rs.getString("address"));
                        order.setOrderStatus(rs.getString("order_status"));
                        order.setPaymentMethod(rs.getString("payment_method"));
                        order.setPaymentStatus(rs.getString("payment_status"));
                        order.setOrderDate(rs.getTimestamp("order_date"));
                    }
                }
            }

            // Check whether the order belongs to this customer
            if (order == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Order not found.");
                return;
            }

            List<Map<String, Object>> orderItems = new ArrayList<>();

            // Retrieve products belonging to the selected order
            try (PreparedStatement ps = connection.prepareStatement(itemsSql)) {

                ps.setInt(1, orderId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Map<String, Object> item = new HashMap<>();

                        item.put("orderItemId",
                                rs.getInt("order_item_id"));

                        item.put("productId",
                                rs.getInt("product_id"));

                        item.put("productName",
                                rs.getString("product_name"));

                        item.put("size",
                                rs.getString("size"));

                        item.put("quantity",
                                rs.getInt("quantity"));

                        item.put("price",
                                rs.getDouble("price"));

                        item.put("subtotal",
                                rs.getDouble("subtotal"));

                        item.put("imageUrl",
                                rs.getString("image_url"));

                        orderItems.add(item);
                    }
                }
            }

            request.setAttribute("order", order);
            request.setAttribute("orderItems", orderItems);

            request.getRequestDispatcher(
                "/WEB-INF/views/order-details.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                "Unable to retrieve order details.", e);
        }
    }
}
