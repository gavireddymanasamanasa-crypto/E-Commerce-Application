
package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.ProductVariant;

public interface ProductVariantDAO {

    // Add a new product variant
    boolean addVariant(ProductVariant variant) throws SQLException;

    // Retrieve variant using variant ID
    ProductVariant getVariantById(int variantId) throws SQLException;

    // Retrieve all variants
    List<ProductVariant> getAllVariants() throws SQLException;

    // Retrieve variants belonging to a product
    List<ProductVariant> getVariantsByProductId(int productId)
            throws SQLException;

    // Retrieve a particular size of a product
    ProductVariant getVariantByProductAndSize(int productId, String size)
            throws SQLException;

    // Update variant details
    boolean updateVariant(ProductVariant variant) throws SQLException;

    // Delete a variant
    boolean deleteVariant(int variantId) throws SQLException;

    // Update variant price
    boolean updateVariantPrice(int variantId, double price)
            throws SQLException;

    // Update stock quantity
    boolean updateStock(int variantId, int stock) throws SQLException;

    // Increase stock quantity
    boolean increaseStock(int variantId, int quantity) throws SQLException;

    // Decrease stock quantity
    boolean decreaseStock(int variantId, int quantity) throws SQLException;

    // Check whether a variant is available
    boolean isVariantAvailable(int variantId) throws SQLException;

    // Retrieve variants that are in stock
    List<ProductVariant> getAvailableVariants(int productId)
            throws SQLException;

    // Retrieve variants by size
    List<ProductVariant> getVariantsBySize(String size) throws SQLException;
}
