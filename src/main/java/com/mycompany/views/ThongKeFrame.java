package com.mycompany.views;

import com.mycompany.config.DatabaseConnection;
import com.mycompany.controllers.SinhVienController;
import com.mycompany.models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ThongKeFrame extends javax.swing.JFrame {
    
    private SinhVienController sinhVienController;
    private User currentUser;
    private DefaultTableModel tableModel;
    
    public ThongKeFrame(User user) {
        this.currentUser = user;
        this.sinhVienController = new SinhVienController();
        initComponents();
        setupTable();
        loadMonHocComboBox();
        setLocationRelativeTo(null);
    }
    
    private void setupTable() {
        String[] columns = {"Mã lớp", "Tên lớp", "Số SV đạt (≥D)", "Tỷ lệ đạt"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableThongKe.setModel(tableModel);
    }
    
    private void loadMonHocComboBox() {
        cmbMonHoc.removeAllItems();
        cmbMonHoc.addItem("-- Chọn môn học --");
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MaMH, TenMH FROM MONHOC ORDER BY TenMH")) {
            
            while (rs.next()) {
                String item = rs.getString("MaMH") + " - " + rs.getString("TenMH");
                cmbMonHoc.addItem(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void thongKeSinhVienDatMon() {
        if (cmbMonHoc.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn môn học!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String selectedItem = (String) cmbMonHoc.getSelectedItem();
        String maMH = selectedItem.split(" - ")[0];
        
        tableModel.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             CallableStatement stmt = conn.prepareCall("CALL sp_ThongKeSinhVienDatMon(?)")) {
            
            stmt.setString(1, maMH);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String maLop = rs.getString("MaLop");
                String tenLop = rs.getString("TenLop");
                int soSVDat = rs.getInt("SoSVDat");
                
                // Tính tổng số SV trong lớp
                int tongSV = getTongSinhVienTrongLop(maLop);
                double tyLe = tongSV > 0 ? (double) soSVDat / tongSV * 100 : 0;
                
                Object[] row = {
                    maLop,
                    tenLop,
                    soSVDat,
                    String.format("%.1f%%", tyLe)
                };
                tableModel.addRow(row);
            }
            
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Không có dữ liệu thống kê cho môn học này!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private int getTongSinhVienTrongLop(String maLop) {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT SoLuongSV FROM LOP WHERE MaLop = ?")) {
            
            stmt.setString(1, maLop);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("SoLuongSV");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    private void xepLoaiHocLuc() {
        String maSV = txtMaSV.getText().trim();
        if (maSV.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sinh viên!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String diemTB = sinhVienController.getDiemTrungBinh(maSV);
        String xepLoai = sinhVienController.getXepLoaiHocLuc(maSV);
        
        if ("N/A".equals(diemTB) || "Chưa có điểm".equals(xepLoai)) {
            lblKetQua.setText("Sinh viên không tồn tại hoặc chưa có điểm!");
            lblKetQua.setForeground(java.awt.Color.RED);
        } else {
            lblKetQua.setText("Xếp loại: " + xepLoai + " (ĐTB: " + diemTB + ")");
            lblKetQua.setForeground(java.awt.Color.BLUE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblMonHoc = new javax.swing.JLabel();
        cmbMonHoc = new javax.swing.JComboBox<>();
        btnXemThongKe = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableThongKe = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        lblMaSV = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        btnXepLoai = new javax.swing.JButton();
        lblKetQua = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnQuayLai = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Thống kê & Báo cáo");
        setMinimumSize(new java.awt.Dimension(900, 600));

        jPanel1.setBackground(new java.awt.Color(33, 150, 243));

        lblTitle.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("THỐNG KÊ & BÁO CÁO");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thống kê sinh viên đạt môn (≥D)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        lblMonHoc.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblMonHoc.setText("Môn học:");

        cmbMonHoc.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        btnXemThongKe.setBackground(new java.awt.Color(76, 175, 80));
        btnXemThongKe.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnXemThongKe.setForeground(new java.awt.Color(255, 255, 255));
        btnXemThongKe.setText("Xem thống kê");
        btnXemThongKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemThongKeActionPerformed(evt);
            }
        });

        tableThongKe.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tableThongKe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã lớp", "Tên lớp", "Số SV đạt (≥D)", "Tỷ lệ đạt"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableThongKe);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblMonHoc)
                        .addGap(18, 18, 18)
                        .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnXemThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMonHoc)
                    .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXemThongKe))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Xếp loại học lực sinh viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        lblMaSV.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblMaSV.setText("Mã sinh viên:");

        txtMaSV.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        btnXepLoai.setBackground(new java.awt.Color(255, 152, 0));
        btnXepLoai.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnXepLoai.setForeground(new java.awt.Color(255, 255, 255));
        btnXepLoai.setText("Xem xếp loại");
        btnXepLoai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXepLoaiActionPerformed(evt);
            }
        });

        lblKetQua.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblKetQua.setForeground(new java.awt.Color(33, 150, 243));
        lblKetQua.setText("Kết quả sẽ hiển thị ở đây");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKetQua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblMaSV)
                        .addGap(18, 18, 18)
                        .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnXepLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaSV)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXepLoai))
                .addGap(18, 18, 18)
                .addComponent(lblKetQua)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        btnQuayLai.setBackground(new java.awt.Color(158, 158, 158));
        btnQuayLai.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnQuayLai.setForeground(new java.awt.Color(255, 255, 255));
        btnQuayLai.setText("Quay lại");
        btnQuayLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuayLaiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnQuayLai, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnQuayLai)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addGap(20, 20, 20)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>                        

    private void btnXemThongKeActionPerformed(java.awt.event.ActionEvent evt) {                                              
        thongKeSinhVienDatMon();
    }                                             

    private void btnXepLoaiActionPerformed(java.awt.event.ActionEvent evt) {                                           
        xepLoaiHocLuc();
    }                                          

    private void btnQuayLaiActionPerformed(java.awt.event.ActionEvent evt) {                                           
        this.dispose();
    }                                          

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnQuayLai;
    private javax.swing.JButton btnXemThongKe;
    private javax.swing.JButton btnXepLoai;
    private javax.swing.JComboBox<String> cmbMonHoc;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblKetQua;
    private javax.swing.JLabel lblMaSV;
    private javax.swing.JLabel lblMonHoc;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tableThongKe;
    private javax.swing.JTextField txtMaSV;
    // End of variables declaration                   
} 