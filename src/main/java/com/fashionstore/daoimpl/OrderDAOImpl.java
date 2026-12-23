
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into Order object
    private Order mapOrder(ResultSet rs) throws SQLException {

        Order order = new Order();

        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setAddress(rs.getString("address"));
        order.setOrderStatus(rs.getString("order_status"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setPaymentStatus(rs.getString("payment_status"));
        order.setOrderDate(rs.getTimestamp("order_date"));

        return order;
    }

    // Place a new order
    @Override
    public boolean placeOrder(Order order) throws SQLException {

        String query = "INSERT INTO orders "
                + "(user_id, total_amount, address, order_status, "
                + "payment_method, payment_status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     query,
                     PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getAddress());
            ps.setString(4, order.getOrderStatus());
            ps.setString(5, order.getPaymentMethod());
            ps.setString(6, order.getPaymentStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        order.setOrderId(rs.getInt(1));
                    }
                }

                return true;
            }
        }

        return false;
    }

    // Retrieve order using order ID
    @Override
    public Order getOrderById(int orderId) throws SQLException {

        String query = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrder(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all orders belonging to a particular user
    @Override
    public List<Order> getOrdersByUserId(int userId)
            throws SQLException {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders "
                + "WHERE user_id = ? ORDER BY order_date DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }

        return orders;
    }

    // Retrieve all orders
    @Override
    public List<Order> getAllOrders() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders ORDER BY order_date DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(mapOrder(rs));
            }
        }

        return orders;
    }

    // Update order details
    @Override
    public boolean updateOrder(Order order) throws SQLException {

        String query = "UPDATE orders SET total_amount = ?, "
                + "address = ?, order_status = ?, "
                + "payment_method = ?, payment_status = ? "
                + "WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, order.getTotalAmount());
            ps.setString(2, order.getAddress());
            ps.setString(3, order.getOrderStatus());
            ps.setString(4, order.getPaymentMethod());
            ps.setString(5, order.getPaymentStatus());
            ps.setInt(6, order.getOrderId());

            return ps.executeUpdate() > 0;
        }
    }

    // Update order status
    @Override
    public boolean updateOrderStatus(int orderId, String orderStatus)
            throws SQLException {

        String query = "UPDATE orders SET order_status = ? "
                + "WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, orderStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Update payment status
    @Override
    public boolean updatePaymentStatus(int orderId, String paymentStatus)
            throws SQLException {

        String query = "UPDATE orders SET payment_status = ? "
                + "WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, paymentStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Update payment method
    @Override
    public boolean updatePaymentMethod(int orderId, String paymentMethod)
            throws SQLException {

        String query = "UPDATE orders SET payment_method = ? "
                + "WHERE order_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, paymentMethod);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Cancel an order
    @Override
    public boolean cancelOrder(int orderId) throws SQLException {

        String query = "UPDATE orders SET order_status = 'CANCELLED' "
                + "WHERE order_id = ? "
                + "AND order_status IN ('PLACED', 'CONFIRMED')";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve orders using order status
    @Override
    public List<Order> getOrdersByStatus(String orderStatus)
            throws SQLException {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders "
                + "WHERE order_status = ? ORDER BY order_date DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, orderStatus);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }

        return orders;
    }

    // Retrieve orders within a date range
    @Override
    public List<Order> getOrdersByDateRange(
            String startDate, String endDate) throws SQLException {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders "
                + "WHERE order_date >= ? AND order_date < DATE_ADD(?, INTERVAL 1 DAY) "
                + "ORDER BY order_date DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, startDate);
            ps.setString(2, endDate);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }

        return orders;
    }

    // Get total number of orders placed by a user
    @Override
    public int getTotalOrdersByUserId(int userId) throws SQLException {

        String query = "SELECT COUNT(*) FROM orders WHERE user_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Calculate total revenue excluding cancelled orders
    @Override
    public double getTotalRevenue() throws SQLException {

        String query = "SELECT COALESCE(SUM(total_amount), 0) "
                + "FROM orders WHERE order_status != 'CANCELLED'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }
        }

        return 0.0;
    }
}

