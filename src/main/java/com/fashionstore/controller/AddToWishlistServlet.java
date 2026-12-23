
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashionstore.dao.WishlistDAO;
import com.fashionstore.daoimpl.WishlistDAOImpl;
import com.fashionstore.model.User;

@WebServlet("/add-to-wishlist")
public class AddToWishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private WishlistDAO wishlistDAO;

    @Override
    public void init() throws ServletException {
        wishlistDAO = new WishlistDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check customer login
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getUserId();

        // Get product ID
        String productIdValue = request.getParameter("productId");

        if (productIdValue == null ||
            !productIdValue.matches("\\d+")) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid product ID."
            );
            return;
        }

        int productId = Integer.parseInt(productIdValue);

        try {

            // Check whether product already exists
            if (wishlistDAO.isProductInWishlist(userId, productId)) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/products?wishlist=exists"
                );
                return;
            }

            // Add product to wishlist
            boolean added = wishlistDAO.addToWishlist(userId, productId);

            if (added) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/products?wishlist=added"
                );
            } else {
                response.sendRedirect(
                    request.getContextPath()
                    + "/products?wishlist=exists"
                );
            }

        } catch (SQLException e) {
            throw new ServletException(
                "Unable to add product to wishlist.", e
            );
        }
    }
}
