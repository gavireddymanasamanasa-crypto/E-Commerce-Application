
package com.fashionstore.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.model.Category;
import com.fashionstore.util.DBConnection;

public class CategoryDAOImpl implements CategoryDAO {

    private Connection getConnection() throws SQLException {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new SQLException("Unable to establish database connection");
        }

        return con;
    }

    // Convert ResultSet into Category object
    private Category mapCategory(ResultSet rs) throws SQLException {

        Category category = new Category();

        category.setCategoryId(rs.getInt("category_id"));
        category.setCategoryName(rs.getString("category_name"));
        category.setDescription(rs.getString("description"));
        category.setImageUrl(rs.getString("image_url"));

        return category;
    }

    // Add a new category
    @Override
    public boolean addCategory(Category category) throws SQLException {

        String query = "INSERT INTO categories "
                + "(category_name, description, image_url) "
                + "VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, category.getCategoryName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImageUrl());

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve category using category ID
    @Override
    public Category getCategoryById(int categoryId) throws SQLException {

        String query = "SELECT * FROM categories WHERE category_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCategory(rs);
                }
            }
        }

        return null;
    }

    // Retrieve category using category name
    @Override
    public Category getCategoryByName(String categoryName)
            throws SQLException {

        String query = "SELECT * FROM categories WHERE category_name = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, categoryName);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCategory(rs);
                }
            }
        }

        return null;
    }

    // Retrieve all categories
    @Override
    public List<Category> getAllCategories() throws SQLException {

        List<Category> categories = new ArrayList<>();

        String query = "SELECT * FROM categories ORDER BY category_id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categories.add(mapCategory(rs));
            }
        }

        return categories;
    }

    // Update category details
    @Override
    public boolean updateCategory(Category category) throws SQLException {

        String query = "UPDATE categories SET category_name = ?, "
                + "description = ?, image_url = ? "
                + "WHERE category_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, category.getCategoryName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImageUrl());
            ps.setInt(4, category.getCategoryId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete category
    @Override
    public boolean deleteCategory(int categoryId) throws SQLException {

        String query = "DELETE FROM categories WHERE category_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, categoryId);

            return ps.executeUpdate() > 0;
        }
    }

    // Check whether category name already exists
    @Override
    public boolean isCategoryExists(String categoryName)
            throws SQLException {

        String query = "SELECT 1 FROM categories WHERE category_name = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, categoryName);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Search categories by name
    @Override
    public List<Category> searchCategories(String keyword)
            throws SQLException {

        List<Category> categories = new ArrayList<>();

        String query = "SELECT * FROM categories "
                + "WHERE category_name LIKE ? "
                + "OR description LIKE ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String searchValue = "%" + keyword + "%";

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    categories.add(mapCategory(rs));
                }
            }
        }

        return categories;
    }
}
