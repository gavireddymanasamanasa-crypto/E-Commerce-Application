
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.daoimpl.UserDAOImpl;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAOImpl();

    // Open Register Page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/register.jsp"
        ).forward(request, response);
    }

    // Process Registration Form
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String password = request.getParameter("password");
        String confirmPassword =
                request.getParameter("confirmPassword");

        // Check empty fields
        if (name == null || email == null ||
            phone == null || address == null ||
            password == null || confirmPassword == null ||
            name.trim().isEmpty() ||
            email.trim().isEmpty() ||
            password.isEmpty()) {

            request.setAttribute(
                "error", "Please fill all required fields.");

            request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp"
            ).forward(request, response);

            return;
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            request.setAttribute(
                "error", "Passwords do not match.");

            request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp"
            ).forward(request, response);

            return;
        }

        try {

            // Check whether email already exists
            if (userDAO.isEmailExists(email)) {

                request.setAttribute(
                    "error", "Email already registered.");

                request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp"
                ).forward(request, response);

                return;
            }

            // Create new user
            User user = new User();

            user.setName(name);
            user.setEmail(email);
            user.setPhone(phone);
            user.setAddress(address);
            user.setPassword(password);
            user.setRole("CUSTOMER");

            // Save user
            boolean isRegistered = userDAO.addUser(user);

            if (isRegistered) {

                response.sendRedirect(
                    request.getContextPath() + "/login");

            } else {

                request.setAttribute(
                    "error", "Registration failed. Please try again.");

                request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp"
                ).forward(request, response);
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to register user", e);
        }
    }
}
