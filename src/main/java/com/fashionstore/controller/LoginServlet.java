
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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAOImpl();

    // Display Login Page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/login.jsp").forward(request, response);
    }

    // Process Login
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            request.setAttribute(
                "error", "Please enter email and password.");

            request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp").forward(request, response);

            return;
        }

        try {

            // Validate User Credentials
            User user = userDAO.login(email.trim(), password);

            if (user != null) {

                // Create Session
                HttpSession session = request.getSession();

                session.setAttribute("user", user);

                // Redirect to Home Page
                response.sendRedirect(
                    request.getContextPath() + "/home");

            } else {

                request.setAttribute(
                    "error", "Invalid email or password.");

                request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp").forward(request, response);
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to login user", e);
        }
    }
}

