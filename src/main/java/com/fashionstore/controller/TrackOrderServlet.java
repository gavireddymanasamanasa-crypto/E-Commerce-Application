
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashionstore.model.User;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

@WebServlet("/track-order")
public class TrackOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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

        String orderIdValue = request.getParameter("orderId");

        if (orderIdValue == null || !orderIdValue.matches("\\d+")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid order ID.");
            return;
        }

        int orderId = Integer.parseInt(orderIdValue);

        String sql = "SELECT order_id, user_id, total_amount, address, "
                   + "order_status, payment_method, payment_status, order_date "
                   + "FROM orders WHERE order_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new ServletException("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, orderId);
                ps.setInt(2, user.getUserId());

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        Order order = new Order();

                        order.setOrderId(rs.getInt("order_id"));
                        order.setUserId(rs.getInt("user_id"));
                        order.setTotalAmount(rs.getDouble("total_amount"));
                        order.setAddress(rs.getString("address"));
                        order.setOrderStatus(rs.getString("order_status"));
                        order.setPaymentMethod(rs.getString("payment_method"));
                        order.setPaymentStatus(rs.getString("payment_status"));
                        order.setOrderDate(rs.getTimestamp("order_date"));

                        request.setAttribute("order", order);

                    } else {
                        response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                "Order not found.");
                        return;
                    }
                }
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/track-order.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to track order.", e);
        }
    }
}
