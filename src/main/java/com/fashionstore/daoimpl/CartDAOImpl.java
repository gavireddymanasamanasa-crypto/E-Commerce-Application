
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into Cart object
    private Cart mapCart(ResultSet rs) throws SQLException {

        Cart cart = new Cart();

        cart.setCartId(rs.getInt("cart_id"));
        cart.setUserId(rs.getInt("user_id"));
        cart.setCreatedAt(rs.getTimestamp("created_at"));

        return cart;
    }

    // Create a new cart for a user
    @Override
    public boolean createCart(Cart cart) throws SQLException {

        String query = "INSERT INTO carts (user_id) VALUES (?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cart.getUserId());

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }

    // Retrieve cart using cart ID
    @Override
    public Cart getCartById(int cartId) throws SQLException {

        String query = "SELECT * FROM carts WHERE cart_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCart(rs);
                }
            }
        }

        return null;
    }

    // Retrieve cart belonging to a particular user
    @Override
    public Cart getCartByUserId(int userId) throws SQLException {

        String query = "SELECT * FROM carts WHERE user_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCart(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all carts
    @Override
    public List<Cart> getAllCarts() throws SQLException {

        List<Cart> carts = new ArrayList<>();

        String query = "SELECT * FROM carts ORDER BY cart_id DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                carts.add(mapCart(rs));
            }
        }

        return carts;
    }

    // Check whether a user already has a cart
    @Override
    public boolean isCartExists(int userId) throws SQLException {

        String query = "SELECT 1 FROM carts WHERE user_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Delete a cart using cart ID
    @Override
    public boolean deleteCart(int cartId) throws SQLException {

        String query = "DELETE FROM carts WHERE cart_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete cart belonging to a user
    @Override
    public boolean deleteCartByUserId(int userId) throws SQLException {

        String query = "DELETE FROM carts WHERE user_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;
        }
    }
}

