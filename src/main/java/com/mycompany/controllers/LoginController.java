package com.mycompany.controllers;

import com.mycompany.config.DatabaseConnection;
import com.mycompany.models.User;
import java.sql.*;

public class LoginController {
    
    public LoginController() {
        // No need to store connection as instance variable
    }
    
    public User authenticate(String username, String password) {
        String sql = "SELECT * FROM USERS WHERE username = ? AND password = ? AND active = true";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setFullName(rs.getString("fullName"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("❌ Lỗi đăng nhập: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        // Kiểm tra mật khẩu cũ trước
        if (authenticate(username, oldPassword) == null) {
            return false;
        }
        
        String sql = "UPDATE USERS SET password = ? WHERE username = ?";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, newPassword);
            stmt.setString(2, username);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("❌ Lỗi đổi mật khẩu: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean isValidUser(String username) {
        String sql = "SELECT COUNT(*) FROM USERS WHERE username = ? AND active = TRUE";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi kiểm tra user: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
} 