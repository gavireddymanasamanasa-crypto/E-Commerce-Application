
package com.fashionstore.util;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.daoimpl.UserDAOImpl;
import com.fashionstore.model.User;

public class TestUserDAO {

    public static void main(String[] args)throws SQLException {

        UserDAO userDAO = new UserDAOImpl();

        // 1. GET ALL USERS
        System.out.println("\n========== ALL USERS ==========");

        List<User> users = userDAO.getAllUsers();

        if (users != null && !users.isEmpty()) {
            for (User u : users) {
                System.out.println("ID: " + u.getUserId());
                System.out.println("Name: " + u.getName());
                System.out.println("Email: " + u.getEmail());
                System.out.println("Phone: " + u.getPhone());
                System.out.println("Role: " + u.getRole());
                System.out.println("----------------------");
            }
        } else {
            System.out.println("No users found");
        }

        // 2. GET USER BY ID
        System.out.println("\n========== GET USER BY ID ==========");

        User userById = userDAO.getUserById(5);

        if (userById != null) {
            System.out.println("ID: " + userById.getUserId());
            System.out.println("Name: " + userById.getName());
            System.out.println("Email: " + userById.getEmail());
        } else {
            System.out.println("User not found with ID 5");
        }

        // 3. GET USER BY EMAIL
        System.out.println("\n========== GET USER BY EMAIL ==========");

        User userByEmail = userDAO.getUserByEmail("manasa@gmail.com");

        if (userByEmail != null) {
            System.out.println("ID: " + userByEmail.getUserId());
            System.out.println("Name: " + userByEmail.getName());
            System.out.println("Email: " + userByEmail.getEmail());
        } else {
            System.out.println("User not found with this email");
        }

        // 4. CHECK WHETHER EMAIL EXISTS
        System.out.println("\n========== CHECK EMAIL EXISTS ==========");

        boolean emailExists =
                userDAO.isEmailExists("manasa@gmail.com");

        if (emailExists) {
            System.out.println("Email already exists");
        } else {
            System.out.println("Email does not exist");
        }

        // 5. GET USERS BY ROLE
        System.out.println("\n========== GET USERS BY ROLE ==========");

        List<User> customers = userDAO.getUsersByRole("CUSTOMER");

        if (customers != null && !customers.isEmpty()) {
            for (User customer : customers) {
                System.out.println(
                        customer.getUserId() + " | " +
                        customer.getName() + " | " +
                        customer.getEmail()
                );
            }
        } else {
            System.out.println("No customers found");
        }

        System.out.println("\n========== USER DAO TESTING COMPLETED ==========");
    }
}
