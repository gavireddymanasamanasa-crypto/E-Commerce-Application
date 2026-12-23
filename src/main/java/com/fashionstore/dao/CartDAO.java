
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Cart;

public interface CartDAO {

    // Create a new cart for a user
    boolean createCart(Cart cart) throws SQLException;

    // Retrieve cart using cart ID
    Cart getCartById(int cartId) throws SQLException;

    // Retrieve cart belonging to a particular user
    Cart getCartByUserId(int userId) throws SQLException;

    // Retrieve all carts
    List<Cart> getAllCarts() throws SQLException;

    // Check whether a user already has a cart
    boolean isCartExists(int userId) throws SQLException;

    // Delete a cart using cart ID
    boolean deleteCart(int cartId) throws SQLException;

    // Delete cart belonging to a user
    boolean deleteCartByUserId(int userId) throws SQLException;
}
