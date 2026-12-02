package com.mycompany;

import com.mycompany.views.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Khởi chạy ứng dụng
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
} 