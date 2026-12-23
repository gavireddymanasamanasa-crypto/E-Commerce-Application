
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.WishlistDAO;
import com.fashionstore.model.WishlistItem;
import com.fashionstore.util.DBConnection;

public class WishlistDAOImpl implements WishlistDAO {

    // Add product to wishlist
    @Override
    public boolean addToWishlist(int userId, int productId)
            throws SQLException {

        String sql = "INSERT IGNORE INTO wishlist (user_id, product_id) "
                   + "VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            return ps.executeUpdate() > 0;
        }
    }

    // Get all wishlist products of a customer
    @Override
    public List<WishlistItem> getWishlistByUserId(int userId)
            throws SQLException {

        List<WishlistItem> wishlist = new ArrayList<>();

        String sql = "SELECT w.wishlist_id, w.user_id, w.product_id, "
                   + "w.added_at, p.product_name, p.description, "
                   + "p.price, p.image_url "
                   + "FROM wishlist w "
                   + "INNER JOIN products p "
                   + "ON w.product_id = p.product_id "
                   + "WHERE w.user_id = ? "
                   + "ORDER BY w.added_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    WishlistItem item = new WishlistItem();

                    item.setWishlistId(rs.getInt("wishlist_id"));
                    item.setUserId(rs.getInt("user_id"));
                    item.setProductId(rs.getInt("product_id"));

                    item.setProductName(rs.getString("product_name"));
                    item.setDescription(rs.getString("description"));
                    item.setPrice(rs.getDouble("price"));
                    item.setImageUrl(rs.getString("image_url"));

                    item.setAddedAt(rs.getTimestamp("added_at"));

                    wishlist.add(item);
                }
            }
        }

        return wishlist;
    }

    // Remove product from wishlist
    @Override
    public boolean removeFromWishlist(int userId, int productId)
            throws SQLException {

        String sql = "DELETE FROM wishlist "
                   + "WHERE user_id = ? AND product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            return ps.executeUpdate() > 0;
        }
    }

    // Check whether product already exists in wishlist
    @Override
    public boolean isProductInWishlist(int userId, int productId)
            throws SQLException {

        String sql = "SELECT 1 FROM wishlist "
                   + "WHERE user_id = ? AND product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
