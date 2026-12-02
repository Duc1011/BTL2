package com.mycompany.controllers;

import com.mycompany.models.Score;
import com.mycompany.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreController {
    
    /**
     * Thêm hoặc cập nhật điểm sinh viên
     */
    public boolean addOrUpdateScore(Score score) {
        String sql = "INSERT INTO KETQUA (MaSV, MaMH, LanThi, DiemTongKet, KetQua) VALUES (?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE DiemTongKet = ?, KetQua = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, score.getMaSV());
            pstmt.setString(2, score.getMaMH());
            pstmt.setInt(3, score.getLanThi());
            pstmt.setDouble(4, score.getDiemTongKet());
            pstmt.setString(5, score.getKetQua());
            pstmt.setDouble(6, score.getDiemTongKet());
            pstmt.setString(7, score.getKetQua());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Xóa điểm sinh viên
     */
    public boolean deleteScore(String maSV, String maMH, int lanThi) {
        String sql = "DELETE FROM KETQUA WHERE MaSV = ? AND MaMH = ? AND LanThi = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maSV);
            pstmt.setString(2, maMH);
            pstmt.setInt(3, lanThi);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Lấy danh sách điểm theo lớp và môn học
     */
    public List<Score> getScoresByClass(String maLop, String maMH) {
        List<Score> scores = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT kq.MaSV, kq.MaMH, kq.LanThi, kq.DiemTongKet, kq.KetQua ");
        sql.append("FROM KETQUA kq ");
        sql.append("JOIN SINHVIEN sv ON kq.MaSV = sv.MaSV ");
        sql.append("WHERE 1=1 ");
        
        if (maLop != null && !maLop.isEmpty()) {
            sql.append("AND sv.MaLop = ? ");
        }
        if (maMH != null && !maMH.isEmpty()) {
            sql.append("AND kq.MaMH = ? ");
        }
        sql.append("ORDER BY kq.MaSV, kq.MaMH, kq.LanThi");
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            
            int paramIndex = 1;
            if (maLop != null && !maLop.isEmpty()) {
                pstmt.setString(paramIndex++, maLop);
            }
            if (maMH != null && !maMH.isEmpty()) {
                pstmt.setString(paramIndex, maMH);
            }
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Score score = new Score(
                    rs.getString("MaSV"),
                    rs.getString("MaMH"),
                    rs.getInt("LanThi"),
                    rs.getDouble("DiemTongKet"),
                    rs.getString("KetQua")
                );
                scores.add(score);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return scores;
    }
    
    /**
     * Lấy điểm của một sinh viên trong một môn học
     */
    public List<Score> getScoresByStudent(String maSV, String maMH) {
        List<Score> scores = new ArrayList<>();
        String sql = "SELECT MaSV, MaMH, LanThi, DiemTongKet, KetQua FROM KETQUA " +
                     "WHERE MaSV = ? AND MaMH = ? ORDER BY LanThi";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maSV);
            pstmt.setString(2, maMH);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Score score = new Score(
                    rs.getString("MaSV"),
                    rs.getString("MaMH"),
                    rs.getInt("LanThi"),
                    rs.getDouble("DiemTongKet"),
                    rs.getString("KetQua")
                );
                scores.add(score);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return scores;
    }
    
    /**
     * Tính điểm trung bình của sinh viên
     */
    public double getAverageScore(String maSV) {
        String sql = "SELECT AVG(DiemTongKet) as avgScore FROM KETQUA WHERE MaSV = ? AND DiemTongKet >= 4.0";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maSV);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("avgScore");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0.0;
    }
    
    /**
     * Lấy danh sách sinh viên đạt môn học (điểm >= 4.0, tức không phải F)
     */
    public List<String> getPassedStudents(String maMH) {
        List<String> passedStudents = new ArrayList<>();
        String sql = "SELECT DISTINCT MaSV FROM KETQUA WHERE MaMH = ? AND DiemTongKet >= 4.0";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maMH);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                passedStudents.add(rs.getString("MaSV"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return passedStudents;
    }
    
    /**
     * Kiểm tra sinh viên có tồn tại không
     */
    public boolean isValidStudent(String maSV) {
        String sql = "SELECT COUNT(*) FROM SINHVIEN WHERE MaSV = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maSV);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Kiểm tra môn học có tồn tại không
     */
    public boolean isValidSubject(String maMH) {
        String sql = "SELECT COUNT(*) FROM MONHOC WHERE MaMH = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maMH);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
} 