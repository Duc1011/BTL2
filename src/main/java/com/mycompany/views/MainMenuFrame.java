package com.mycompany.views;

import com.mycompany.models.User;
import com.mycompany.views.SinhVienManagementFrame;
import com.mycompany.views.SinhVienInfoFrame;
import com.mycompany.views.ThongKeFrame;
import com.mycompany.views.SinhVienListFrame;
import com.mycompany.views.LopManagementFrame;
import com.mycompany.views.MonHocManagementFrame;
import com.mycompany.views.ScoreManagementFrame;
import com.mycompany.views.LoginFrame;
import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends javax.swing.JFrame {
    
    private User currentUser;
    
    public MainMenuFrame(User user) {
        this.currentUser = user;
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        customizeMenuForUser();
    }
    
    private void customizeMenuForUser() {
        lblWelcome.setText("Xin chào, " + currentUser.getFullName() + " (" + getRoleDisplayName() + ")");
        
        // Ẩn/hiện menu theo quyền user
        switch (currentUser.getRole()) {
            case "student":
                // Sinh viên chỉ được xem thông tin
                btnSinhVienManagement.setText("<html><center>XEM THÔNG TIN<br>CÁ NHÂN</center></html>");
                btnLopManagement.setEnabled(false);
                btnMonHocManagement.setEnabled(false);
                btnThongKe.setEnabled(false);
                btnBaoCao.setText("<html><center>XEM DANH SÁCH<br>LỚP</center></html>");
                btnNhapDiem.setEnabled(false);
                break;
            case "teacher":
                // Giáo viên có đầy đủ quyền
                break;
            case "admin":
                // Admin có đầy đủ quyền
                break;
        }
    }
    
    private String getRoleDisplayName() {
        switch (currentUser.getRole()) {
            case "admin": return "Quản trị viên";
            case "teacher": return "Giáo viên";
            case "student": return "Sinh viên";
            default: return currentUser.getRole();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btnSinhVienManagement = new javax.swing.JButton();
        btnThongKe = new javax.swing.JButton();
        btnBaoCao = new javax.swing.JButton();
        btnLopManagement = new javax.swing.JButton();
        btnMonHocManagement = new javax.swing.JButton();
        btnNhapDiem = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu chính - Hệ thống quản lý sinh viên");

        jPanel1.setBackground(new java.awt.Color(33, 150, 243));

        lblTitle.setFont(new java.awt.Font("Arial", 1, 28)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("HỆ THỐNG QUẢN LÝ SINH VIÊN");

        lblWelcome.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("Xin chào, [Tên người dùng]");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng chính", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 16))); // NOI18N

        btnSinhVienManagement.setBackground(new java.awt.Color(76, 175, 80));
        btnSinhVienManagement.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSinhVienManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnSinhVienManagement.setText("<html><center>QUẢN LÝ<br>SINH VIÊN</center></html>");
        btnSinhVienManagement.setPreferredSize(new java.awt.Dimension(150, 80));
        btnSinhVienManagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSinhVienManagementActionPerformed(evt);
            }
        });

        btnThongKe.setBackground(new java.awt.Color(255, 152, 0));
        btnThongKe.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnThongKe.setForeground(new java.awt.Color(255, 255, 255));
        btnThongKe.setText("<html><center>THỐNG KÊ<br>& TÌM KIẾM</center></html>");
        btnThongKe.setPreferredSize(new java.awt.Dimension(150, 80));
        btnThongKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongKeActionPerformed(evt);
            }
        });

        btnBaoCao.setBackground(new java.awt.Color(156, 39, 176));
        btnBaoCao.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnBaoCao.setForeground(new java.awt.Color(255, 255, 255));
        btnBaoCao.setText("<html><center>DANH SÁCH<br>SINH VIÊN</center></html>");
        btnBaoCao.setPreferredSize(new java.awt.Dimension(150, 80));
        btnBaoCao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBaoCaoActionPerformed(evt);
            }
        });

        btnLopManagement.setBackground(new java.awt.Color(3, 169, 244));
        btnLopManagement.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLopManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnLopManagement.setText("<html><center>QUẢN LÝ<br>LỚP</center></html>");
        btnLopManagement.setPreferredSize(new java.awt.Dimension(150, 80));
        btnLopManagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLopManagementActionPerformed(evt);
            }
        });

        btnMonHocManagement.setBackground(new java.awt.Color(121, 85, 72));
        btnMonHocManagement.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnMonHocManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnMonHocManagement.setText("<html><center>QUẢN LÝ<br>MÔN HỌC</center></html>");
        btnMonHocManagement.setPreferredSize(new java.awt.Dimension(150, 80));
        btnMonHocManagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMonHocManagementActionPerformed(evt);
            }
        });

        btnNhapDiem.setBackground(new java.awt.Color(103, 58, 183));
        btnNhapDiem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnNhapDiem.setForeground(new java.awt.Color(255, 255, 255));
        btnNhapDiem.setText("<html><center>NHẬP ĐIỂM<br>SINH VIÊN</center></html>");
        btnNhapDiem.setPreferredSize(new java.awt.Dimension(150, 80));
        btnNhapDiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhapDiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnSinhVienManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnBaoCao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnLopManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnMonHocManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnNhapDiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSinhVienManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBaoCao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLopManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMonHocManagement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNhapDiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        btnLogout.setBackground(new java.awt.Color(244, 67, 54));
        btnLogout.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Đăng xuất");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(btnLogout)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblWelcome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(lblWelcome)
                .addGap(30, 30, 30)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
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

    private void btnSinhVienManagementActionPerformed(java.awt.event.ActionEvent evt) {                                                      
        if (currentUser.getRole().equals("student")) {
            // Sinh viên chỉ xem thông tin của mình
            new SinhVienInfoFrame(currentUser).setVisible(true);
        } else {
            // Admin/Teacher vào form quản lý sinh viên
            new SinhVienManagementFrame(currentUser).setVisible(true);
        }
    }                                                     

    private void btnThongKeActionPerformed(java.awt.event.ActionEvent evt) {                                           
        new ThongKeFrame(currentUser).setVisible(true);
    }                                          

    private void btnBaoCaoActionPerformed(java.awt.event.ActionEvent evt) {                                          
        // Mở form danh sách sinh viên theo lớp (yêu cầu 3.2)
        new SinhVienListFrame(currentUser).setVisible(true);
    }                                         

    private void btnLopManagementActionPerformed(java.awt.event.ActionEvent evt) {                                                 
        new LopManagementFrame(currentUser).setVisible(true);
    }                                                

    private void btnMonHocManagementActionPerformed(java.awt.event.ActionEvent evt) {                                                    
        new MonHocManagementFrame(currentUser).setVisible(true);
    }                                                   

    private void btnNhapDiemActionPerformed(java.awt.event.ActionEvent evt) {                                            
        new ScoreManagementFrame(currentUser).setVisible(true);
    }                                         

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {                                          
        int option = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn đăng xuất?", 
            "Xác nhận đăng xuất", 
            JOptionPane.YES_NO_OPTION);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }                                         

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnBaoCao;
    private javax.swing.JButton btnNhapDiem;
    private javax.swing.JButton btnLopManagement;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMonHocManagement;
    private javax.swing.JButton btnSinhVienManagement;
    private javax.swing.JButton btnThongKe;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblWelcome;
    // End of variables declaration                   
} 