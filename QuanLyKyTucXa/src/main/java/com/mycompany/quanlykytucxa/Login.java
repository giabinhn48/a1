package com.mycompany.quanlykytucxa;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPassWord;
    private JLabel lblTieude, lblUser, lblPass;
    private JButton btnDangnhap, btnDangKy;

    public Login() {
        initJFrame();
    }

    private void initJFrame() {
        setTitle("Quản lý ký túc xá");
        setSize(400, 260);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initForm();
        setVisible(true);
    }

    private void initForm() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        // Tiêu đề 
        lblTieude = new JLabel("ĐĂNG NHẬP", JLabel.CENTER);
        lblTieude.setFont(new Font("Arial", Font.BOLD, 26));
        lblTieude.setForeground(Color.BLUE);
        mainPanel.add(lblTieude, BorderLayout.NORTH);

        // Form đăng nhập đăng ký 
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));

        lblUser = new JLabel("Tên đăng nhập:");
        txtUser = new JTextField(15);

        lblPass = new JLabel("Mật khẩu:");
        txtPassWord = new JPasswordField(15);

        formPanel.add(lblUser);
        formPanel.add(txtUser);
        formPanel.add(lblPass);
        formPanel.add(txtPassWord);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Các nút
        JPanel buttonPanel = new JPanel();
        btnDangnhap = new JButton("Đăng nhập");
        btnDangKy = new JButton("Đăng ký");
        buttonPanel.add(btnDangnhap);
        buttonPanel.add(btnDangKy);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        btnDangnhap.addActionListener((e) -> {
            new QuanLyKyTucXa();
            this.dispose();
        });
    }
    public static void main(String[] args) {
        new Login();
    }
}
