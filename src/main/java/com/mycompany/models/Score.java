package com.mycompany.models;

public class Score {
    private String maSV;
    private String maMH;
    private int lanThi;
    private double diemTongKet;
    private String ketQua;
    
    // Constructor mặc định
    public Score() {}
    
    // Constructor đầy đủ
    public Score(String maSV, String maMH, int lanThi, double diemTongKet, String ketQua) {
        this.maSV = maSV;
        this.maMH = maMH;
        this.lanThi = lanThi;
        this.diemTongKet = diemTongKet;
        this.ketQua = ketQua;
    }
    
    // Getters and Setters
    public String getMaSV() {
        return maSV;
    }
    
    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }
    
    public String getMaMH() {
        return maMH;
    }
    
    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }
    
    public int getLanThi() {
        return lanThi;
    }
    
    public void setLanThi(int lanThi) {
        this.lanThi = lanThi;
    }
    
    public double getDiemTongKet() {
        return diemTongKet;
    }
    
    public void setDiemTongKet(double diemTongKet) {
        this.diemTongKet = diemTongKet;
        // Tự động cập nhật kết quả theo thang điểm chữ
        this.ketQua = convertToLetterGrade(diemTongKet);
    }
    
    public String getKetQua() {
        return ketQua;
    }
    
    public void setKetQua(String ketQua) {
        this.ketQua = ketQua;
    }
    
    // Utility methods
    public boolean isDat() {
        return !("F".equals(ketQua));
    }
    
    // Chuyển đổi điểm số thành điểm chữ theo thang điểm Việt Nam
    public static String convertToLetterGrade(double diem) {
        if (diem >= 9.5) return "A+";
        else if (diem >= 8.5) return "A";
        else if (diem >= 8.0) return "B+";
        else if (diem >= 7.0) return "B";
        else if (diem >= 6.5) return "C+";
        else if (diem >= 5.5) return "C";
        else if (diem >= 5.0) return "D+";
        else if (diem >= 4.0) return "D";
        else return "F";
    }
    
    public String getXepLoai() {
        switch (ketQua) {
            case "A+": return "Xuất sắc";
            case "A": return "Giỏi";
            case "B+": 
            case "B": return "Khá";
            case "C+":
            case "C": return "Trung bình";
            case "D+":
            case "D": return "Yếu";
            case "F": return "Kém";
            default: return "Chưa xác định";
        }
    }
    
    @Override
    public String toString() {
        return String.format("Score{maSV='%s', maMH='%s', lanThi=%d, diem=%.1f, ketQua='%s'}", 
                maSV, maMH, lanThi, diemTongKet, ketQua);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Score score = (Score) obj;
        return maSV.equals(score.maSV) && maMH.equals(score.maMH) && lanThi == score.lanThi;
    }
    
    @Override
    public int hashCode() {
        return (maSV + maMH + lanThi).hashCode();
    }
}