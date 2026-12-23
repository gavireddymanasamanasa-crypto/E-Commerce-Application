
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.User;

public interface UserDAO {

    // Register a new user
    boolean addUser(User user) throws SQLException;

    // Retrieve user using user ID
    User getUserById(int userId) throws SQLException;

    // Retrieve user using email
    User getUserByEmail(String email) throws SQLException;

    // Check whether email already exists
    boolean isEmailExists(String email) throws SQLException;

    // Validate login using email and password
    User login(String email, String password) throws SQLException;

    // Update user profile
    boolean updateUser(User user) throws SQLException;

    // Update user password
    boolean updatePassword(int userId, String newPassword) throws SQLException;

    // Delete user
    boolean deleteUser(int userId) throws SQLException;

    // Retrieve all users
    List<User> getAllUsers() throws SQLException;

    // Retrieve users based on role
    List<User> getUsersByRole(String role) throws SQLException;
}

