
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.CartItem;

public interface CartItemDAO {

    // Add a product to the cart
    boolean addCartItem(CartItem cartItem) throws SQLException;

    // Retrieve cart item using cart item ID
    CartItem getCartItemById(int cartItemId) throws SQLException;

    // Retrieve all items in a particular cart
    List<CartItem> getCartItemsByCartId(int cartId) throws SQLException;

    // Retrieve a particular variant in a cart
    CartItem getCartItemByCartAndVariant(int cartId, int variantId)
            throws SQLException;

    // Update cart item quantity
    boolean updateQuantity(int cartItemId, int quantity) throws SQLException;

    // Increase cart item quantity
    boolean increaseQuantity(int cartItemId, int quantity) throws SQLException;

    // Decrease cart item quantity
    boolean decreaseQuantity(int cartItemId, int quantity) throws SQLException;

    // Remove a particular item from the cart
    boolean removeCartItem(int cartItemId) throws SQLException;

    // Remove all items from a cart
    boolean clearCart(int cartId) throws SQLException;

    // Get total number of items in a cart
    int getTotalItems(int cartId) throws SQLException;

    // Calculate total cart amount
    double getCartTotal(int cartId) throws SQLException;

    // Check whether a cart contains a particular variant
    boolean isVariantInCart(int cartId, int variantId) throws SQLException;
}
