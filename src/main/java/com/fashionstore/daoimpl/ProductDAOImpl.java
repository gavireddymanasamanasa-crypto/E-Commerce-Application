
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into Product object
    private Product mapProduct(ResultSet rs) throws SQLException {

        Product product = new Product();

        product.setProductId(rs.getInt("product_id"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setProductName(rs.getString("product_name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getDouble("price"));
        product.setImageUrl(rs.getString("image_url"));
        product.setCreatedAt(rs.getTimestamp("created_at"));

        return product;
    }

    // Add a new product
    @Override
    public boolean addProduct(Product product) throws SQLException {

        String query = "INSERT INTO products "
                + "(category_id, product_name, description, price, image_url) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setDouble(4, product.getPrice());
            ps.setString(5, product.getImageUrl());

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve product using product ID
    @Override
    public Product getProductById(int productId) throws SQLException {

        String query = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProduct(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all products
    @Override
    public List<Product> getAllProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products ORDER BY product_id DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    // Update product details
    @Override
    public boolean updateProduct(Product product) throws SQLException {

        String query = "UPDATE products SET category_id = ?, "
                + "product_name = ?, description = ?, price = ?, "
                + "image_url = ? WHERE product_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setDouble(4, product.getPrice());
            ps.setString(5, product.getImageUrl());
            ps.setInt(6, product.getProductId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete product
    @Override
    public boolean deleteProduct(int productId) throws SQLException {

        String query = "DELETE FROM products WHERE product_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            return ps.executeUpdate() > 0;
        }
    }

    // Search products by name or keyword
    @Override
    public List<Product> searchProducts(String keyword)
            throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products "
                + "WHERE product_name LIKE ? OR description LIKE ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String searchValue = "%" + keyword + "%";

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    // Retrieve products by category
    @Override
    public List<Product> getProductsByCategory(int categoryId)
            throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products WHERE category_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    // Filter products by price range
    @Override
    public List<Product> filterProductsByPrice(
            double minPrice, double maxPrice) throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products "
                + "WHERE price BETWEEN ? AND ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    // Filter products by size
    @Override
    public List<Product> getProductsBySize(String size)
            throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT DISTINCT p.* FROM products p "
                + "INNER JOIN product_variants pv "
                + "ON p.product_id = pv.product_id "
                + "WHERE pv.size = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, size);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    // Retrieve products that are in stock
    @Override
    public List<Product> getAvailableProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT DISTINCT p.* FROM products p "
                + "INNER JOIN product_variants pv "
                + "ON p.product_id = pv.product_id "
                + "WHERE pv.stock > 0";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    // Sort products by price (low to high)
    @Override
    public List<Product> sortProductsByPriceLowToHigh()
            throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products ORDER BY price ASC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    // Sort products by price (high to low)
    @Override
    public List<Product> sortProductsByPriceHighToLow()
            throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products ORDER BY price DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    // Retrieve newest products
    @Override
    public List<Product> getNewestProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products "
                + "ORDER BY created_at DESC";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    // Retrieve products with pagination
    @Override
    public List<Product> getProductsByPagination(int offset, int limit)
            throws SQLException {

        List<Product> products = new ArrayList<>();

        if (offset < 0 || limit <= 0) {
            throw new IllegalArgumentException(
                    "Offset must be non-negative and limit must be positive");
        }

        String query = "SELECT * FROM products "
                + "ORDER BY product_id DESC LIMIT ? OFFSET ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, limit);
            ps.setInt(2, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    // Count total number of products
    @Override
    public int getTotalProductCount() throws SQLException {

        String query = "SELECT COUNT(*) FROM products";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
}
