
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

public class CartItemDAOImpl implements CartItemDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Common SELECT query to retrieve cart item and product details
    private static final String SELECT_CART_ITEM =
            "SELECT ci.cart_item_id, ci.cart_id, ci.variant_id, ci.quantity, "
          + "p.product_name AS product_name, "
          + "p.image_url AS product_image, "
          + "pv.size AS size, "
          + "pv.price AS price "
          + "FROM cart_items ci "
          + "INNER JOIN product_variants pv "
          + "ON ci.variant_id = pv.variant_id "
          + "INNER JOIN products p "
          + "ON pv.product_id = p.product_id ";

    // Convert ResultSet into CartItem object
    private CartItem mapCartItem(ResultSet rs) throws SQLException {

        CartItem item = new CartItem();

        item.setCartItemId(rs.getInt("cart_item_id"));
        item.setCartId(rs.getInt("cart_id"));
        item.setVariantId(rs.getInt("variant_id"));
        item.setQuantity(rs.getInt("quantity"));

        // Additional product details
        item.setProductName(rs.getString("product_name"));
        item.setProductImage(rs.getString("product_image"));
        item.setSize(rs.getString("size"));
        item.setPrice(rs.getDouble("price"));

        return item;
    }

    // Add a product to the cart
    // If the same variant already exists, increase quantity
    @Override
    public boolean addCartItem(CartItem cartItem) throws SQLException {

        if (cartItem.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "INSERT INTO cart_items "
                + "(cart_id, variant_id, quantity) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "quantity = quantity + VALUES(quantity)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartItem.getCartId());
            ps.setInt(2, cartItem.getVariantId());
            ps.setInt(3, cartItem.getQuantity());

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve cart item using cart item ID
    @Override
    public CartItem getCartItemById(int cartItemId) throws SQLException {

        String query = SELECT_CART_ITEM
                + "WHERE ci.cart_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCartItem(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all items in a particular cart
    @Override
    public List<CartItem> getCartItemsByCartId(int cartId)
            throws SQLException {

        List<CartItem> items = new ArrayList<>();

        String query = SELECT_CART_ITEM
                + "WHERE ci.cart_id = ? "
                + "ORDER BY ci.cart_item_id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    items.add(mapCartItem(rs));
                }
            }
        }

        return items;
    }

    // Retrieve a particular variant in a cart
    @Override
    public CartItem getCartItemByCartAndVariant(
            int cartId, int variantId) throws SQLException {

        String query = SELECT_CART_ITEM
                + "WHERE ci.cart_id = ? AND ci.variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);
            ps.setInt(2, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCartItem(rs);
                }
            }
        }

        return null;
    }

    // Update cart item quantity
    @Override
    public boolean updateQuantity(int cartItemId, int quantity)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "UPDATE cart_items "
                + "SET quantity = ? WHERE cart_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Increase cart item quantity
    @Override
    public boolean increaseQuantity(int cartItemId, int quantity)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "UPDATE cart_items "
                + "SET quantity = quantity + ? "
                + "WHERE cart_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Decrease cart item quantity
    @Override
    public boolean decreaseQuantity(int cartItemId, int quantity)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "UPDATE cart_items "
                + "SET quantity = quantity - ? "
                + "WHERE cart_item_id = ? AND quantity > ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;
        }
    }

    // Remove a particular item from the cart
    @Override
    public boolean removeCartItem(int cartItemId) throws SQLException {

        String query = "DELETE FROM cart_items WHERE cart_item_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    // Remove all items from a cart
    @Override
    public boolean clearCart(int cartId) throws SQLException {

        String query = "DELETE FROM cart_items WHERE cart_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            ps.executeUpdate();
            return true;
        }
    }

    // Get total number of items in a cart
    @Override
    public int getTotalItems(int cartId) throws SQLException {

        String query = "SELECT COALESCE(SUM(quantity), 0) "
                + "FROM cart_items WHERE cart_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Calculate total cart amount using variant prices
    @Override
    public double getCartTotal(int cartId) throws SQLException {

        String query = "SELECT COALESCE(SUM(ci.quantity * pv.price), 0) "
                + "FROM cart_items ci "
                + "INNER JOIN product_variants pv "
                + "ON ci.variant_id = pv.variant_id "
                + "WHERE ci.cart_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }

        return 0.0;
    }

    // Check whether a cart contains a particular variant
    @Override
    public boolean isVariantInCart(int cartId, int variantId)
            throws SQLException {

        String query = "SELECT 1 FROM cart_items "
                + "WHERE cart_id = ? AND variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, cartId);
            ps.setInt(2, variantId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
