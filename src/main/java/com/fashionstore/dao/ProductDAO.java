
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Product;

public interface ProductDAO {

    // Add a new product
    boolean addProduct(Product product) throws SQLException;

    // Retrieve product using product ID
    Product getProductById(int productId) throws SQLException;

    // Retrieve all products
    List<Product> getAllProducts() throws SQLException;

    // Update product details
    boolean updateProduct(Product product) throws SQLException;

    // Delete product
    boolean deleteProduct(int productId) throws SQLException;

    // Search products by name or keyword
    List<Product> searchProducts(String keyword) throws SQLException;

    // Retrieve products by category
    List<Product> getProductsByCategory(int categoryId) throws SQLException;

    // Filter products by price range
    List<Product> filterProductsByPrice(double minPrice, double maxPrice)
            throws SQLException;

    // Filter products by size
    List<Product> getProductsBySize(String size) throws SQLException;

    // Retrieve products that are in stock
    List<Product> getAvailableProducts() throws SQLException;

    // Sort products by price (low to high)
    List<Product> sortProductsByPriceLowToHigh() throws SQLException;

    // Sort products by price (high to low)
    List<Product> sortProductsByPriceHighToLow() throws SQLException;

    // Retrieve newest products
    List<Product> getNewestProducts() throws SQLException;

    // Retrieve products with pagination
    List<Product> getProductsByPagination(int offset, int limit)
            throws SQLException;

    // Count total number of products
    int getTotalProductCount() throws SQLException;
}
