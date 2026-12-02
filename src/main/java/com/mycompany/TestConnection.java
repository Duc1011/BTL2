package com.mycompany;

import com.mycompany.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("🔧 KIỂM TRA KẾT NỐI DATABASE...");
        System.out.println("=" .repeat(50));
        
        DatabaseConnection db = DatabaseConnection.getInstance();
        
        if (db.testConnection()) {
            System.out.println("✅ Kết nối database thành công!");
            
            // Test truy vấn cơ bản
            try (Connection conn = db.getConnection();
                 Statement stmt = conn.createStatement()) {
                
                // Kiểm tra bảng USERS
                System.out.println("\n📋 KIỂM TRA BẢNG USERS:");
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM USERS");
                if (rs.next()) {
                    System.out.println("   - Số lượng users: " + rs.getInt("total"));
                }
                
                // Kiểm tra bảng SINHVIEN
                System.out.println("\n👥 KIỂM TRA BẢNG SINHVIEN:");
                rs = stmt.executeQuery("SELECT COUNT(*) as total FROM SINHVIEN");
                if (rs.next()) {
                    System.out.println("   - Số lượng sinh viên: " + rs.getInt("total"));
                }
                
                // Kiểm tra bảng LOP
                System.out.println("\n🏫 KIỂM TRA BẢNG LOP:");
                rs = stmt.executeQuery("SELECT COUNT(*) as total FROM LOP");
                if (rs.next()) {
                    System.out.println("   - Số lượng lớp: " + rs.getInt("total"));
                }
                
                // Kiểm tra stored procedures
                System.out.println("\n⚙️ KIỂM TRA STORED PROCEDURES:");
                rs = stmt.executeQuery("SHOW PROCEDURE STATUS WHERE Db = 'qlsinhvien_db'");
                while (rs.next()) {
                    System.out.println("   - " + rs.getString("Name"));
                }
                
                // Kiểm tra functions
                System.out.println("\n🔧 KIỂM TRA FUNCTIONS:");
                rs = stmt.executeQuery("SHOW FUNCTION STATUS WHERE Db = 'qlsinhvien_db'");
                while (rs.next()) {
                    System.out.println("   - " + rs.getString("Name"));
                }
                
                System.out.println("\n✅ TẤT CẢ KIỂM TRA HOÀN TẤT!");
                
            } catch (Exception e) {
                System.err.println("❌ Lỗi khi test truy vấn: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("❌ Không thể kết nối database!");
            System.err.println("\n🔍 HƯỚNG DẪN KHẮC PHỤC:");
            System.err.println("1. Kiểm tra MySQL Server đã chạy chưa");
            System.err.println("2. Tạo database: CREATE DATABASE qlsinhvien_db;");
            System.err.println("3. Chạy file database/TaoBang.sql");
            System.err.println("4. Kiểm tra username/password trong DatabaseConnection.java");
        }
    }
} 