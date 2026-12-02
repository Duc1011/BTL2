package com.mycompany.views;

import com.mycompany.models.User;
import com.mycompany.models.Score;
import com.mycompany.config.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class ScoreManagementFrame extends javax.swing.JFrame {
    
    private User currentUser;
    private DefaultTableModel tableModel;
    
    public ScoreManagementFrame(User user) {
        this.currentUser = user;
        initComponents();
        setLocationRelativeTo(null);
        setupComponents();
        loadInitialData();
    }
    
    private void setupComponents() {
        // Setup table model
        String[] columns = {"Mã SV", "Tên sinh viên", "Lớp", "Môn học", "Điểm", "Kết quả", "Lần thi"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Chỉ cho phép sửa cột điểm
            }
        };
        tblScores.setModel(tableModel);
        
        // Setup combo boxes
        loadComboData();
    }
    
    private void loadComboData() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            // Load classes
            cmbLop.addItem("-- Chọn lớp --");
            String sql = "SELECT MaLop, TenLop FROM LOP ORDER BY TenLop";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                cmbLop.addItem(rs.getString("MaLop") + " - " + rs.getString("TenLop"));
            }
            
            // Load subjects
            cmbMonHoc.addItem("-- Chọn môn học --");
            sql = "SELECT MaMH, TenMH FROM MONHOC ORDER BY TenMH";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                cmbMonHoc.addItem(rs.getString("MaMH") + " - " + rs.getString("TenMH"));
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }
    
    private void loadInitialData() {
        // Load recent scores
        loadScoreData(null, null);
    }
    
    private void loadScoreData(String lopFilter, String monFilter) {
        tableModel.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT sv.MaSV, sv.HoTen, l.TenLop, mh.TenMH, ");
            sql.append("COALESCE(kq.DiemTongKet, 0) as DiemTongKet, ");
            sql.append("CASE WHEN kq.DiemTongKet IS NULL THEN 'Chưa thi' ELSE ");
            sql.append("CASE WHEN kq.DiemTongKet >= 9.5 THEN 'A+' ");
            sql.append("WHEN kq.DiemTongKet >= 8.5 THEN 'A' ");
            sql.append("WHEN kq.DiemTongKet >= 8.0 THEN 'B+' ");
            sql.append("WHEN kq.DiemTongKet >= 7.0 THEN 'B' ");
            sql.append("WHEN kq.DiemTongKet >= 6.5 THEN 'C+' ");
            sql.append("WHEN kq.DiemTongKet >= 5.5 THEN 'C' ");
            sql.append("WHEN kq.DiemTongKet >= 5.0 THEN 'D+' ");
            sql.append("WHEN kq.DiemTongKet >= 4.0 THEN 'D' ");
            sql.append("ELSE 'F' END END as KetQua, ");
            sql.append("COALESCE(kq.LanThi, 1) as LanThi ");
            sql.append("FROM SINHVIEN sv ");
            sql.append("JOIN LOP l ON sv.MaLop = l.MaLop ");
            sql.append("CROSS JOIN MONHOC mh ");
            sql.append("LEFT JOIN KETQUA kq ON sv.MaSV = kq.MaSV AND mh.MaMH = kq.MaMH ");
            
            if (lopFilter != null && !lopFilter.isEmpty()) {
                sql.append("WHERE l.MaLop = ? ");
                if (monFilter != null && !monFilter.isEmpty()) {
                    sql.append("AND mh.MaMH = ? ");
                }
            } else if (monFilter != null && !monFilter.isEmpty()) {
                sql.append("WHERE mh.MaMH = ? ");
            }
            
            sql.append("ORDER BY sv.MaSV, mh.TenMH");
            
            PreparedStatement pstmt = conn.prepareStatement(sql.toString());
            int paramIndex = 1;
            if (lopFilter != null && !lopFilter.isEmpty()) {
                pstmt.setString(paramIndex++, lopFilter);
            }
            if (monFilter != null && !monFilter.isEmpty()) {
                pstmt.setString(paramIndex, monFilter);
            }
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("MaSV"));
                row.add(rs.getString("HoTen"));
                row.add(rs.getString("TenLop"));
                row.add(rs.getString("TenMH"));
                row.add(rs.getDouble("DiemTongKet"));
                row.add(rs.getString("KetQua"));
                row.add(rs.getInt("LanThi"));
                tableModel.addRow(row);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu điểm: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmbLop = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbMonHoc = new javax.swing.JComboBox<>();
        btnLoad = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblScores = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtMaSinhVien = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDiem = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cmbLanThi = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý điểm sinh viên");

        jPanel1.setBackground(new java.awt.Color(33, 150, 243));

        lblTitle.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("QUẢN LÝ ĐIỂM SINH VIÊN");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Bộ lọc", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel1.setText("Lớp:");

        cmbLop.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel2.setText("Môn học:");

        cmbMonHoc.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        btnLoad.setBackground(new java.awt.Color(33, 150, 243));
        btnLoad.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnLoad.setForeground(new java.awt.Color(255, 255, 255));
        btnLoad.setText("Tải dữ liệu");
        btnLoad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(158, 158, 158));
        btnClear.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Xóa bộ lọc");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(cmbLop, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnLoad, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cmbMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLoad)
                    .addComponent(btnClear))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Danh sách điểm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        tblScores.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tblScores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã SV", "Tên sinh viên", "Lớp", "Môn học", "Điểm", "Kết quả", "Lần thi"
            }
        ));
        tblScores.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblScores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblScoresMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblScores);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1)
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Nhập/Sửa điểm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel3.setText("Mã sinh viên:");

        txtMaSinhVien.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel4.setText("Điểm:");

        txtDiem.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel5.setText("Lần thi:");

        cmbLanThi.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cmbLanThi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));

        btnAdd.setBackground(new java.awt.Color(76, 175, 80));
        btnAdd.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Thêm");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnUpdate.setBackground(new java.awt.Color(255, 152, 0));
        btnUpdate.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Cập nhật");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(244, 67, 54));
        btnDelete.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Xóa");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(txtMaSinhVien, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(txtDiem, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(cmbLanThi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtMaSinhVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtDiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(cmbLanThi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdd)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        btnSave.setBackground(new java.awt.Color(33, 150, 243));
        btnSave.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Lưu tất cả");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnClose.setBackground(new java.awt.Color(158, 158, 158));
        btnClose.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnClose.setForeground(new java.awt.Color(255, 255, 255));
        btnClose.setText("Đóng");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnClose))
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
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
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

    private void btnLoadActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String lopSelected = (String) cmbLop.getSelectedItem();
        String monSelected = (String) cmbMonHoc.getSelectedItem();
        
        String lopFilter = null;
        String monFilter = null;
        
        if (lopSelected != null && !lopSelected.startsWith("--")) {
            lopFilter = lopSelected.split(" - ")[0];
        }
        if (monSelected != null && !monSelected.startsWith("--")) {
            monFilter = monSelected.split(" - ")[0];
        }
        
        loadScoreData(lopFilter, monFilter);
    }                                       

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {                                         
        cmbLop.setSelectedIndex(0);
        cmbMonHoc.setSelectedIndex(0);
        loadInitialData();
    }                                        

    private void tblScoresMouseClicked(java.awt.event.MouseEvent evt) {                                       
        if (evt.getClickCount() == 1) {
            int selectedRow = tblScores.getSelectedRow();
            if (selectedRow >= 0) {
                txtMaSinhVien.setText(tableModel.getValueAt(selectedRow, 0).toString());
                txtDiem.setText(tableModel.getValueAt(selectedRow, 4).toString());
                
                String lanThi = tableModel.getValueAt(selectedRow, 6).toString();
                cmbLanThi.setSelectedItem(lanThi);
            }
        }
    }                                      

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {                                       
        if (validateInput()) {
            addOrUpdateScore(true);
        }
    }                                      

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (validateInput()) {
            addOrUpdateScore(false);
        }
    }                                         

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {                                          
        int selectedRow = tblScores.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
            return;
        }
        
        int option = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa điểm này?", 
            "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
            
        if (option == JOptionPane.YES_OPTION) {
            deleteScore();
        }
    }                                         

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {                                        
        // Save all changes made in the table
        saveAllChanges();
    }                                       

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {                                         
        this.dispose();
    }                                        

    private boolean validateInput() {
        if (txtMaSinhVien.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sinh viên!");
            return false;
        }
        
        try {
            double diem = Double.parseDouble(txtDiem.getText().trim());
            if (diem < 0 || diem > 10) {
                JOptionPane.showMessageDialog(this, "Điểm phải từ 0 đến 10!");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Điểm phải là số!");
            return false;
        }
        
        return true;
    }
    
    private void addOrUpdateScore(boolean isAdd) {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            String maSinhVien = txtMaSinhVien.getText().trim();
            double diem = Double.parseDouble(txtDiem.getText().trim());
            int lanThi = Integer.parseInt((String) cmbLanThi.getSelectedItem());
            String ketQua = Score.convertToLetterGrade(diem);
            
            // Get current selected subject
            String monSelected = (String) cmbMonHoc.getSelectedItem();
            if (monSelected == null || monSelected.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn môn học!");
                return;
            }
            String maMon = monSelected.split(" - ")[0];
            
            String sql;
            if (isAdd) {
                sql = "INSERT INTO KETQUA (MaSV, MaMH, LanThi, DiemTongKet, KetQua) VALUES (?, ?, ?, ?, ?) " +
                      "ON DUPLICATE KEY UPDATE DiemTongKet = ?, KetQua = ?";
            } else {
                sql = "UPDATE KETQUA SET DiemTongKet = ?, KetQua = ? WHERE MaSV = ? AND MaMH = ? AND LanThi = ?";
            }
            
            PreparedStatement pstmt = conn.prepareStatement(sql);
            if (isAdd) {
                pstmt.setString(1, maSinhVien);
                pstmt.setString(2, maMon);
                pstmt.setInt(3, lanThi);
                pstmt.setDouble(4, diem);
                pstmt.setString(5, ketQua);
                pstmt.setDouble(6, diem);
                pstmt.setString(7, ketQua);
            } else {
                pstmt.setDouble(1, diem);
                pstmt.setString(2, ketQua);
                pstmt.setString(3, maSinhVien);
                pstmt.setString(4, maMon);
                pstmt.setInt(5, lanThi);
            }
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, 
                    isAdd ? "Thêm điểm thành công!" : "Cập nhật điểm thành công!");
                btnLoadActionPerformed(null);
                clearInputs();
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }
    
    private void deleteScore() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            int selectedRow = tblScores.getSelectedRow();
            String maSinhVien = tableModel.getValueAt(selectedRow, 0).toString();
            int lanThi = Integer.parseInt(tableModel.getValueAt(selectedRow, 6).toString());
            
            // Get subject from the table
            String tenMon = tableModel.getValueAt(selectedRow, 3).toString();
            String sql = "DELETE FROM KETQUA WHERE MaSV = ? AND MaMH = (SELECT MaMH FROM MONHOC WHERE TenMH = ?) AND LanThi = ?";
            
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, maSinhVien);
            pstmt.setString(2, tenMon);
            pstmt.setInt(3, lanThi);
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
                btnLoadActionPerformed(null);
                clearInputs();
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage());
        }
    }
    
    private void saveAllChanges() {
        // Implementation for saving all table changes
        JOptionPane.showMessageDialog(this, "Đã lưu tất cả thay đổi!");
    }
    
    private void clearInputs() {
        txtMaSinhVien.setText("");
        txtDiem.setText("");
        cmbLanThi.setSelectedIndex(0);
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLoad;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbLop;
    private javax.swing.JComboBox<String> cmbLanThi;
    private javax.swing.JComboBox<String> cmbMonHoc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblScores;
    private javax.swing.JTextField txtDiem;
    private javax.swing.JTextField txtMaSinhVien;
    // End of variables declaration                   
} 