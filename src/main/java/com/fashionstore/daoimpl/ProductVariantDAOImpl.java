
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.util.DBConnection;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into ProductVariant object
    private ProductVariant mapVariant(ResultSet rs) throws SQLException {

        ProductVariant variant = new ProductVariant();

        variant.setVariantId(rs.getInt("variant_id"));
        variant.setProductId(rs.getInt("product_id"));
        variant.setSize(rs.getString("size"));
        variant.setPrice(rs.getDouble("price"));
        variant.setStock(rs.getInt("stock"));

        return variant;
    }

    // Add a new product variant
    @Override
    public boolean addVariant(ProductVariant variant) throws SQLException {

        String query = "INSERT INTO product_variants "
                + "(product_id, size, price, stock) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setDouble(3, variant.getPrice());
            ps.setInt(4, variant.getStock());

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve variant using variant ID
    @Override
    public ProductVariant getVariantById(int variantId) throws SQLException {

        String query = "SELECT * FROM product_variants WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapVariant(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all variants
    @Override
    public List<ProductVariant> getAllVariants() throws SQLException {

        List<ProductVariant> variants = new ArrayList<>();

        String query = "SELECT * FROM product_variants ORDER BY variant_id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                variants.add(mapVariant(rs));
            }
        }

        return variants;
    }

    // Retrieve variants belonging to a product
    @Override
    public List<ProductVariant> getVariantsByProductId(int productId)
            throws SQLException {

        List<ProductVariant> variants = new ArrayList<>();

        String query = "SELECT * FROM product_variants WHERE product_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    variants.add(mapVariant(rs));
                }
            }
        }

        return variants;
    }

    // Retrieve a particular size of a product
    @Override
    public ProductVariant getVariantByProductAndSize(
            int productId, String size) throws SQLException {

        String query = "SELECT * FROM product_variants "
                + "WHERE product_id = ? AND size = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);
            ps.setString(2, size);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapVariant(rs);
                }
            }
        }

        return null;
    }

    // Update variant details
    @Override
    public boolean updateVariant(ProductVariant variant) throws SQLException {

        String query = "UPDATE product_variants SET product_id = ?, "
                + "size = ?, price = ?, stock = ? WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setDouble(3, variant.getPrice());
            ps.setInt(4, variant.getStock());
            ps.setInt(5, variant.getVariantId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a variant
    @Override
    public boolean deleteVariant(int variantId) throws SQLException {

        String query = "DELETE FROM product_variants WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, variantId);

            return ps.executeUpdate() > 0;
        }
    }

    // Update variant price
    @Override
    public boolean updateVariantPrice(int variantId, double price)
            throws SQLException {

        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        String query = "UPDATE product_variants "
                + "SET price = ? WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, price);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;
        }
    }

    // Update stock quantity
    @Override
    public boolean updateStock(int variantId, int stock)
            throws SQLException {

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        String query = "UPDATE product_variants "
                + "SET stock = ? WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, stock);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;
        }
    }

    // Increase stock quantity
    @Override
    public boolean increaseStock(int variantId, int quantity)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "UPDATE product_variants "
                + "SET stock = stock + ? WHERE variant_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;
        }
    }

    // Decrease stock quantity without allowing negative stock
    @Override
    public boolean decreaseStock(int variantId, int quantity)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        String query = "UPDATE product_variants "
                + "SET stock = stock - ? "
                + "WHERE variant_id = ? AND stock >= ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;
        }
    }

    // Check whether a variant is available
    @Override
    public boolean isVariantAvailable(int variantId) throws SQLException {

        String query = "SELECT 1 FROM product_variants "
                + "WHERE variant_id = ? AND stock > 0";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Retrieve variants that are in stock
    @Override
    public List<ProductVariant> getAvailableVariants(int productId)
            throws SQLException {

        List<ProductVariant> variants = new ArrayList<>();

        String query = "SELECT * FROM product_variants "
                + "WHERE product_id = ? AND stock > 0";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    variants.add(mapVariant(rs));
                }
            }
        }

        return variants;
    }

    // Retrieve variants by size
    @Override
    public List<ProductVariant> getVariantsBySize(String size)
            throws SQLException {

        List<ProductVariant> variants = new ArrayList<>();

        String query = "SELECT * FROM product_variants WHERE size = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, size);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    variants.add(mapVariant(rs));
                }
            }
        }

        return variants;
    }
}
