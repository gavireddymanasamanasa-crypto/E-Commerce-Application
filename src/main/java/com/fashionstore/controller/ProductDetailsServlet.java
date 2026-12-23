
package com.fashionstore.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.daoimpl.ProductDAOImpl;
import com.fashionstore.daoimpl.ProductVariantDAOImpl;
import com.fashionstore.model.Product;
import com.fashionstore.model.ProductVariant;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductDAO productDAO = new ProductDAOImpl();

    private final ProductVariantDAO variantDAO =
            new ProductVariantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String productIdParam = request.getParameter("productId");

        if (productIdParam == null ||
                !productIdParam.matches("[0-9]+")) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Product ID"
            );
            return;
        }

        try {
            int productId = Integer.parseInt(productIdParam);

            if (productId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid Product ID"
                );
                return;
            }

            // Retrieve product
            Product product = productDAO.getProductById(productId);

            if (product == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Product not found"
                );
                return;
            }

            // Retrieve available variants
            List<ProductVariant> variants =
                    variantDAO.getVariantsByProductId(productId);

            // Set product information
            request.setAttribute("product", product);
            request.setAttribute("variants", variants);

            // Success message after adding to cart
            if ("true".equals(request.getParameter("added"))) {
                request.setAttribute(
                        "successMessage",
                        "Product added to cart successfully!"
                );
            }

            // Forward to Product Details JSP
            request.getRequestDispatcher(
                    "/WEB-INF/views/product-details.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Product ID"
            );

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load Product Details",
                    e
            );
        }
    }
}
