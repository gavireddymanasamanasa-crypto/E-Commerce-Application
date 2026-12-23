
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.OrderItem;

public interface OrderItemDAO {

    // Add an item to an order
    boolean addOrderItem(OrderItem orderItem) throws SQLException;

    // Retrieve order item using order item ID
    OrderItem getOrderItemById(int orderItemId) throws SQLException;

    // Retrieve all items belonging to an order
    List<OrderItem> getOrderItemsByOrderId(int orderId)
            throws SQLException;

    // Retrieve all order items
    List<OrderItem> getAllOrderItems() throws SQLException;

    // Update order item details
    boolean updateOrderItem(OrderItem orderItem) throws SQLException;

    // Delete an order item
    boolean deleteOrderItem(int orderItemId) throws SQLException;

    // Delete all items belonging to an order
    boolean deleteOrderItemsByOrderId(int orderId) throws SQLException;

    // Calculate subtotal for an order item
    double calculateSubtotal(int orderItemId) throws SQLException;

    // Calculate total amount for an order
    double calculateOrderTotal(int orderId) throws SQLException;

    // Get total quantity of items in an order
    int getTotalQuantityByOrderId(int orderId) throws SQLException;
}
