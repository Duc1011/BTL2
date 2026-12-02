package com.mycompany.controllers;

import com.mycompany.config.DatabaseConnection;
import com.mycompany.models.SinhVien;
import com.mycompany.models.Lop;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienController {
    
    public SinhVienController() {
        // No need to store connection as instance variable
    }
    
    // Thêm sinh viên sử dụng stored procedure
    public boolean insertSinhVien(SinhVien sv) {
        String sql = "CALL sp_InsertSinhVien(?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             CallableStatement stmt = connection.prepareCall(sql)) {
            
            stmt.setString(1, sv.getMaSV());
            stmt.setString(2, sv.getHoTen());
            stmt.setDate(3, sv.getNgaySinh());
            stmt.setString(4, sv.getGioiTinh());
            stmt.setString(5, sv.getDiaChi());
            stmt.setString(6, sv.getEmail());
            stmt.setString(7, sv.getSdt());
            stmt.setString(8, sv.getMaLop());
            
            stmt.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    
    // Cập nhật sinh viên sử dụng stored procedure
    public boolean updateSinhVien(SinhVien sv) {
        String sql = "CALL sp_UpdateSinhVien(?, ?, ?, ?, ?, ?)";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             CallableStatement stmt = connection.prepareCall(sql)) {
            
            stmt.setString(1, sv.getMaSV());
            stmt.setString(2, sv.getHoTen());
            stmt.setDate(3, sv.getNgaySinh());
            stmt.setString(4, sv.getEmail());
            stmt.setString(5, sv.getSdt());
            stmt.setString(6, sv.getMaLop());
            
            stmt.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    
    // Xóa sinh viên sử dụng stored procedure
    public boolean deleteSinhVien(String maSV) {
        String sql = "CALL sp_DeleteSinhVien(?)";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             CallableStatement stmt = connection.prepareCall(sql)) {
            
            stmt.setString(1, maSV);
            stmt.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    
    // Lấy danh sách tất cả sinh viên
    public List<SinhVien> getAllSinhVien() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT sv.*, l.TenLop FROM SINHVIEN sv JOIN LOP l ON sv.MaLop = l.MaLop ORDER BY sv.HoTen";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setNgaySinh(rs.getDate("NgaySinh"));
                sv.setGioiTinh(rs.getString("GioiTinh"));
                sv.setDiaChi(rs.getString("DiaChi"));
                sv.setEmail(rs.getString("Email"));
                sv.setSdt(rs.getString("Sdt"));
                sv.setMaLop(rs.getString("MaLop"));
                sv.setTenLop(rs.getString("TenLop"));
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }
    
    // Lấy danh sách sinh viên theo lớp sử dụng stored procedure
    public List<SinhVien> getSinhVienByLop(String maLop) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "CALL sp_ListSinhVienByLop(?)";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             CallableStatement stmt = connection.prepareCall(sql)) {
            
            stmt.setString(1, maLop);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setNgaySinh(rs.getDate("NgaySinh"));
                sv.setGioiTinh(rs.getString("GioiTinh"));
                sv.setDiaChi(rs.getString("DiaChi"));
                sv.setEmail(rs.getString("Email"));
                sv.setSdt(rs.getString("Sdt"));
                sv.setMaLop(rs.getString("MaLop"));
                sv.setTenLop(rs.getString("TenLop"));
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }
    
    // Lấy danh sách tất cả lớp
    public List<Lop> getAllLop() {
        List<Lop> list = new ArrayList<>();
        String sql = "SELECT l.*, k.TenKhoa FROM LOP l JOIN KHOA k ON l.MaKhoa = k.MaKhoa ORDER BY l.TenLop";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Lop lop = new Lop();
                lop.setMaLop(rs.getString("MaLop"));
                lop.setTenLop(rs.getString("TenLop"));
                lop.setMaKhoa(rs.getString("MaKhoa"));
                lop.setTenKhoa(rs.getString("TenKhoa"));
                lop.setSoLuongSV(rs.getInt("SoLuongSV"));
                list.add(lop);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }

    public SinhVien getSinhVienById(String maSV) {
        String sql = "SELECT sv.*, l.TenLop FROM SINHVIEN sv JOIN LOP l ON sv.MaLop = l.MaLop WHERE sv.MaSV = ?";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, maSV);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setNgaySinh(rs.getDate("NgaySinh"));
                sv.setGioiTinh(rs.getString("GioiTinh"));
                sv.setDiaChi(rs.getString("DiaChi"));
                sv.setEmail(rs.getString("Email"));
                sv.setSdt(rs.getString("Sdt"));
                sv.setMaLop(rs.getString("MaLop"));
                sv.setTenLop(rs.getString("TenLop"));
                return sv;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    // Tính điểm trung bình sử dụng function
    public String getDiemTrungBinh(String maSV) {
        String sql = "SELECT fn_TinhDiemTrungBinh(?) as dtb";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, maSV);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                double dtb = rs.getDouble("dtb");
                if (rs.wasNull()) {
                    return "Chưa có điểm";
                }
                return String.format("%.2f", dtb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return "N/A";
    }
    
    // Xếp loại học lực sử dụng function
    public String getXepLoaiHocLuc(String maSV) {
        String sql = "SELECT fn_XepLoaiHocLuc(?) as xepLoai";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            
            stmt.setString(1, maSV);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("xepLoai");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return "N/A";
    }
    
    // Tạo mã sinh viên tự động
    public String generateMaSV() {
        String sql = "SELECT MAX(CAST(SUBSTRING(MaSV, 3) AS UNSIGNED)) as maxId FROM SINHVIEN WHERE MaSV LIKE '23%'";
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                if (maxId == 0) {
                    return "23090001"; // Mã đầu tiên
                }
                return String.format("230%05d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return "23090001"; // Mặc định
    }
    
    // Tìm kiếm sinh viên
    public List<SinhVien> searchSinhVien(String keyword, String lopFilter) {
        List<SinhVien> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT sv.*, l.TenLop FROM SINHVIEN sv JOIN LOP l ON sv.MaLop = l.MaLop WHERE 1=1");
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (sv.MaSV LIKE ? OR sv.HoTen LIKE ? OR sv.Email LIKE ?)");
        }
        
        if (lopFilter != null && !lopFilter.equals("-- Chọn lớp --")) {
            sql.append(" AND sv.MaLop = ?");
        }
        
        sql.append(" ORDER BY sv.HoTen");
        
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql.toString())) {
            
            int paramIndex = 1;
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                String searchPattern = "%" + keyword.trim() + "%";
                stmt.setString(paramIndex++, searchPattern);
                stmt.setString(paramIndex++, searchPattern);
                stmt.setString(paramIndex++, searchPattern);
            }
            
            if (lopFilter != null && !lopFilter.equals("-- Chọn lớp --")) {
                stmt.setString(paramIndex, lopFilter);
            }
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setNgaySinh(rs.getDate("NgaySinh"));
                sv.setGioiTinh(rs.getString("GioiTinh"));
                sv.setDiaChi(rs.getString("DiaChi"));
                sv.setEmail(rs.getString("Email"));
                sv.setSdt(rs.getString("Sdt"));
                sv.setMaLop(rs.getString("MaLop"));
                sv.setTenLop(rs.getString("TenLop"));
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }
} 