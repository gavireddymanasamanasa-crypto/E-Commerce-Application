
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;

import com.fashionstore.daoimpl.CategoryDAOImpl;
import com.fashionstore.daoimpl.ProductDAOImpl;

import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final CategoryDAO categoryDAO = new CategoryDAOImpl();

    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Get all categories
            List<Category> categories =
                    categoryDAO.getAllCategories();

            // Get latest products
            List<Product> latestProducts =
                    productDAO.getNewestProducts();

            // Store categories and products in request
            request.setAttribute("categories", categories);

            request.setAttribute("latestProducts", latestProducts);

            // Forward to Home JSP
            request.getRequestDispatcher("/WEB-INF/views/home.jsp")
                   .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException("Unable to load Home Page", e);
        }
    }
}
