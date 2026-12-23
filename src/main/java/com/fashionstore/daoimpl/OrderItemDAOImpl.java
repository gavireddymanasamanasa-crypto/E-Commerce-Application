
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into OrderItem object
    private OrderItem mapOrderItem(ResultSet rs) throws SQLException {

        OrderItem item = new OrderItem();

        item.setOrderItemId(rs.getInt("order_item_id"));
        item.setOrderId(rs.getInt("order_id"));
        item.setProductId(rs.getInt("product_id"));
        item.setVariantId(rs.getInt("variant_id"));
        item.setProductName(rs.getString("product_name"));
        item.setSize(rs.getString("size"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getDouble("price"));
        item.setSubtotal(rs.getDouble("subtotal"));

        return item;
    }

    // Add a new order item
    @Override
    public boolean addOrderItem(OrderItem orderItem) throws SQLException {

        if (orderItem.getQuantity() <= 0 || orderItem.getPrice() < 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive and price cannot be negative");
        }

        String query = "INSERT INTO order_items "
                + "(order_id, product_id, variant_id, product_name, "
                + "size, quantity, price, subtotal) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getProductId());
            ps.setInt(3, orderItem.getVariantId());
            ps.setString(4, orderItem.getProductName());
            ps.setString(5, orderItem.getSize());
            ps.setInt(6, orderItem.getQuantity());
            ps.setDouble(7, orderItem.getPrice());

            double subtotal = orderItem.getQuantity() * orderItem.getPrice();

            ps.setDouble(8, subtotal);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                orderItem.setSubtotal(subtotal);
                return true;
            }
        }

        return false;
    }

    // Retrieve an order item using its ID
    @Override
    public OrderItem getOrderItemById(int orderItemId)
            throws SQLException {

        String query = "SELECT * FROM order_items "
                + "WHERE order_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrderItem(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all items belonging to a particular order
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId)
            throws SQLException {

        List<OrderItem> items = new ArrayList<>();

        String query = "SELECT * FROM order_items WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    items.add(mapOrderItem(rs));
                }
            }
        }

        return items;
    }

    // Retrieve all order items
    @Override
    public List<OrderItem> getAllOrderItems() throws SQLException {

        List<OrderItem> items = new ArrayList<>();

        String query = "SELECT * FROM order_items "
                + "ORDER BY order_item_id DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                items.add(mapOrderItem(rs));
            }
        }

        return items;
    }

    // Update an existing order item
    @Override
    public boolean updateOrderItem(OrderItem orderItem)
            throws SQLException {

        if (orderItem.getQuantity() <= 0 || orderItem.getPrice() < 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive and price cannot be negative");
        }

        String query = "UPDATE order_items SET "
                + "product_name = ?, size = ?, quantity = ?, "
                + "price = ?, subtotal = ? "
                + "WHERE order_item_id = ?";

        double subtotal = orderItem.getQuantity() * orderItem.getPrice();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, orderItem.getProductName());
            ps.setString(2, orderItem.getSize());
            ps.setInt(3, orderItem.getQuantity());
            ps.setDouble(4, orderItem.getPrice());
            ps.setDouble(5, subtotal);
            ps.setInt(6, orderItem.getOrderItemId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                orderItem.setSubtotal(subtotal);
                return true;
            }
        }

        return false;
    }

    // Delete a particular order item
    @Override
    public boolean deleteOrderItem(int orderItemId)
            throws SQLException {

        String query = "DELETE FROM order_items "
                + "WHERE order_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete all items belonging to an order
    @Override
    public boolean deleteOrderItemsByOrderId(int orderId)
            throws SQLException {

        String query = "DELETE FROM order_items WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            return ps.executeUpdate() >= 0;
        }
    }

    // Calculate subtotal of a particular order item
    @Override
    public double calculateSubtotal(int orderItemId)
            throws SQLException {

        String query = "SELECT quantity * price FROM order_items "
                + "WHERE order_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }

        return 0.0;
    }

    // Calculate total amount of an order
    @Override
    public double calculateOrderTotal(int orderId)
            throws SQLException {

        String query = "SELECT COALESCE(SUM(subtotal), 0) "
                + "FROM order_items WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }

        return 0.0;
    }

    // Calculate total quantity of products in an order
    @Override
    public int getTotalQuantityByOrderId(int orderId)
            throws SQLException {

        String query = "SELECT COALESCE(SUM(quantity), 0) "
                + "FROM order_items WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }
}

