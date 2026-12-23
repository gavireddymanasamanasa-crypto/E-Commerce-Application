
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

@WebServlet("/products")
public class ProductsServlet extends HttpServlet {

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

            // Get selected category ID
            String categoryIdParam =
                    request.getParameter("categoryId");

            List<Product> products;

            // Display products based on selected category
            if (categoryIdParam != null &&
                    !categoryIdParam.trim().isEmpty()) {

                int categoryId = Integer.parseInt(categoryIdParam);

                products =
                        productDAO.getProductsByCategory(categoryId);

                request.setAttribute(
                        "selectedCategoryId", categoryId
                );

            } else {

                // Display all products
                products = productDAO.getAllProducts();
            }

            // Send data to JSP
            request.setAttribute("categories", categories);
            request.setAttribute("products", products);

            // Open Products page
            request.getRequestDispatcher(
                    "/WEB-INF/views/products.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid category ID"
            );

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load Products Page", e
            );
        }
    }
}
