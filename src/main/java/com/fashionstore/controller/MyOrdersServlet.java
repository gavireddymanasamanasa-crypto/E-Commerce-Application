
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashionstore.model.User;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check customer login
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        int userId = user.getUserId();

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT order_id, user_id, total_amount, address, " +
                     "order_status, payment_method, payment_status, order_date " +
                     "FROM orders WHERE user_id = ? ORDER BY order_date DESC";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                throw new ServletException("Database connection failed.");
            }

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Order order = new Order();

                        order.setOrderId(rs.getInt("order_id"));
                        order.setUserId(rs.getInt("user_id"));
                        order.setTotalAmount(rs.getDouble("total_amount"));
                        order.setAddress(rs.getString("address"));
                        order.setOrderStatus(rs.getString("order_status"));
                        order.setPaymentMethod(rs.getString("payment_method"));
                        order.setPaymentStatus(rs.getString("payment_status"));
                        order.setOrderDate(rs.getTimestamp("order_date"));

                        orders.add(order);
                    }
                }
            }

            request.setAttribute("orders", orders);

            request.getRequestDispatcher(
                "/WEB-INF/views/my-orders.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to retrieve customer orders.", e);
        }
    }
}
