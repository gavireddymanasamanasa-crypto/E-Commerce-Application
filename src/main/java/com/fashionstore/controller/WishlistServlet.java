
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashionstore.dao.WishlistDAO;
import com.fashionstore.daoimpl.WishlistDAOImpl;
import com.fashionstore.model.User;
import com.fashionstore.model.WishlistItem;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private WishlistDAO wishlistDAO;

    @Override
    public void init() throws ServletException {
        wishlistDAO = new WishlistDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check customer login
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getUserId();

        try {

            // Retrieve wishlist products for this customer
            List<WishlistItem> wishlistItems =
                    wishlistDAO.getWishlistByUserId(userId);

            // Send wishlist products to JSP
            request.setAttribute("wishlistItems", wishlistItems);

            // Open wishlist page
            request.getRequestDispatcher(
                "/WEB-INF/views/wishlist.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to retrieve wishlist products.", e
            );
        }
    }
}
