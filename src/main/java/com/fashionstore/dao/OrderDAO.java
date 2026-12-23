
package com.fashionstore.dao;

import java.sql.SQLException;

import java.util.List;

import com.fashionstore.model.Order;

public interface OrderDAO {

    // Place a new order
    boolean placeOrder(Order order) throws SQLException;

    // Retrieve order using order ID
    Order getOrderById(int orderId) throws SQLException;

    // Retrieve all orders belonging to a user
    List<Order> getOrdersByUserId(int userId) throws SQLException;

    // Retrieve all orders
    List<Order> getAllOrders() throws SQLException;

    // Update order details
    boolean updateOrder(Order order) throws SQLException;

    // Update order status
    boolean updateOrderStatus(int orderId, String orderStatus)
            throws SQLException;

    // Update payment status
    boolean updatePaymentStatus(int orderId, String paymentStatus)
            throws SQLException;

    // Update payment method
    boolean updatePaymentMethod(int orderId, String paymentMethod)
            throws SQLException;

    // Cancel an order
    boolean cancelOrder(int orderId) throws SQLException;

    // Retrieve orders by order status
    List<Order> getOrdersByStatus(String orderStatus) throws SQLException;

    // Retrieve orders within a date range
    List<Order> getOrdersByDateRange(String startDate, String endDate)
            throws SQLException;

    // Get total number of orders placed by a user
    int getTotalOrdersByUserId(int userId) throws SQLException;

    // Calculate total revenue from orders
    double getTotalRevenue() throws SQLException;
}
