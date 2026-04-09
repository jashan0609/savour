package com.savour.dao;

import com.savour.model.Dish;
import com.savour.util.DBconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DishDAO {

    // READ all dishes
    public List<Dish> findAll() {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM dishes";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Dish d = new Dish();
                d.setDishId(rs.getInt("dish_id"));
                d.setDishName(rs.getString("dish_name"));
                d.setDescription(rs.getString("description"));
                d.setPrice(rs.getDouble("price"));
                d.setCategoryId(rs.getInt("category_id"));
                d.setImageUrl(rs.getString("image_url"));
                d.setDateAdded(rs.getString("date_added"));
                dishes.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dishes;
    }

    // READ one dish by ID
    public Dish findById(int id) {
        String sql = "SELECT * FROM dishes WHERE dish_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Dish d = new Dish();
                d.setDishId(rs.getInt("dish_id"));
                d.setDishName(rs.getString("dish_name"));
                d.setDescription(rs.getString("description"));
                d.setPrice(rs.getDouble("price"));
                d.setCategoryId(rs.getInt("category_id"));
                d.setImageUrl(rs.getString("image_url"));
                d.setDateAdded(rs.getString("date_added"));
                return d;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // CREATE a new dish
    public void insert(Dish dish) {
        String sql = "INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dish.getDishName());
            ps.setString(2, dish.getDescription());
            ps.setDouble(3, dish.getPrice());
            ps.setInt(4, dish.getCategoryId());
            ps.setString(5, dish.getImageUrl());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE an existing dish
    public void update(Dish dish) {
        String sql = "UPDATE dishes SET dish_name = ?, description = ?, price = ?, category_id = ?, image_url = ? WHERE dish_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dish.getDishName());
            ps.setString(2, dish.getDescription());
            ps.setDouble(3, dish.getPrice());
            ps.setInt(4, dish.getCategoryId());
            ps.setString(5, dish.getImageUrl());
            ps.setInt(6, dish.getDishId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE a dish
    public void delete(int id) {
        String sql = "DELETE FROM dishes WHERE dish_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH dishes by name (for Ajax search)
    public List<Dish> searchByName(String keyword) {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM dishes WHERE LOWER(dish_name) LIKE ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Dish d = new Dish();
                d.setDishId(rs.getInt("dish_id"));
                d.setDishName(rs.getString("dish_name"));
                d.setDescription(rs.getString("description"));
                d.setPrice(rs.getDouble("price"));
                d.setCategoryId(rs.getInt("category_id"));
                d.setImageUrl(rs.getString("image_url"));
                d.setDateAdded(rs.getString("date_added"));
                dishes.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dishes;
    }

    // FILTER dishes by category
    public List<Dish> findByCategory(int categoryId) {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM dishes WHERE category_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Dish d = new Dish();
                d.setDishId(rs.getInt("dish_id"));
                d.setDishName(rs.getString("dish_name"));
                d.setDescription(rs.getString("description"));
                d.setPrice(rs.getDouble("price"));
                d.setCategoryId(rs.getInt("category_id"));
                d.setImageUrl(rs.getString("image_url"));
                d.setDateAdded(rs.getString("date_added"));
                dishes.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dishes;
    }
}