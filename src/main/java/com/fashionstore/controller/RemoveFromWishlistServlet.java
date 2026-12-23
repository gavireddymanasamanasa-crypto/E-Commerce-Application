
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

@WebServlet("/remove-from-wishlist")
public class RemoveFromWishlistServlet extends HttpServlet {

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

        // Check whether customer is logged in
        HttpSession session = request.getSession(false);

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

        int productId;

        try {
            productId = Integer.parseInt(productIdValue);
        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid product ID."
            );
            return;
        }

        try {

            // Remove only this customer's wishlist entry
            boolean removed =
                wishlistDAO.removeFromWishlist(userId, productId);

            if (removed) {
                response.sendRedirect(
                    request.getContextPath() + "/wishlist?removed=true"
                );
            } else {
                response.sendRedirect(
                    request.getContextPath() + "/wishlist?notFound=true"
                );
            }

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to remove product from wishlist.", e
            );
        }
    }
}
