
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.WishlistItem;

public interface WishlistDAO {

    // Add a product to the customer's wishlist
    boolean addToWishlist(int userId, int productId) throws SQLException;

    // Get all wishlist products for a particular customer
    List<WishlistItem> getWishlistByUserId(int userId) throws SQLException;

    // Remove a product from the customer's wishlist
    boolean removeFromWishlist(int userId, int productId) throws SQLException;

    // Check whether a product is already in the wishlist
    boolean isProductInWishlist(int userId, int productId) throws SQLException;
}
