/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlykytucxa;

import MyConnect.DAOPhong;
import MyConnect.ListPhong;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author leman
 */
public class FormThemPhong extends JFrame {

    private JLabel tieude;
    private JTextField txtMaPhong, txtSucChua, txtSonguoihientai;
    private JTextArea txtMoTa;
    private JButton btnThem, btnThoat;
    private JComboBox<String> cbTTphong;

    public FormThemPhong() {
        initFrame();
    }

    public static void main(String[] args) {
        FormThemPhong addphong = new FormThemPhong();
    }

    private void initFrame() {
        this.setTitle("Quản lý ký túc xá");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initFormThemPhong();
        setVisible(true);
    }

    private void initFormThemPhong() {
        JPanel formThemphong = new JPanel(new BorderLayout(10, 10));
        formThemphong.setBorder(new EmptyBorder(10, 20, 10, 20));

        tieude = new JLabel("Thêm phòng", JLabel.CENTER);
        tieude.setFont(new Font("Arial", Font.BOLD, 26));
        tieude.setForeground(Color.BLUE);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaPhong = new JTextField(15);
        txtSucChua = new JTextField(5);
        txtSonguoihientai = new JTextField(5);

        cbTTphong = new JComboBox<>();
        LoadtinhtrangPhong();
        txtMoTa = new JTextArea(3, 20);

        // Mã phòng
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Mã phòng:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        inputPanel.add(txtMaPhong, gbc);

        // Sức chứa
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Sức chứa:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        inputPanel.add(txtSucChua, gbc);
        // Số người hiện tại 
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Số người hiện tại:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        inputPanel.add(txtSonguoihientai, gbc);

        // Tình trạng
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Tình trạng:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        inputPanel.add(cbTTphong, gbc);

        // Mô tả
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Mô tả:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        inputPanel.add(new JScrollPane(txtMoTa), gbc);

        JPanel button = new JPanel();
        btnThem= new JButton("Thêm");
        btnThoat = new JButton("Thoát");
        button.add(btnThoat);
        button.add(btnThem);

        formThemphong.add(tieude, BorderLayout.NORTH);
        formThemphong.add(inputPanel, BorderLayout.CENTER);
        formThemphong.add(button, BorderLayout.SOUTH);
        this.add(formThemphong);

        btnThem.addActionListener((e) -> Themphong());
        btnThoat.addActionListener((e) -> {
            this.dispose();
        });

    }

    private void LoadtinhtrangPhong() {
        cbTTphong.removeAllItems();
        cbTTphong.addItem("Trống");
        cbTTphong.addItem("Đầy");
        cbTTphong.addItem("Đang sửa");
    }

    private void ClearForm() {
        txtMaPhong.setText("");
        txtSucChua.setText("");
        txtSonguoihientai.setText("");
        txtMoTa.setText("");
        cbTTphong.setSelectedIndex(0);
    }

    private void Themphong() {
        String maphong = txtMaPhong.getText().trim();
        int succhua = Integer.parseInt(txtSucChua.getText().trim());
        int songuoihientai = Integer.parseInt(txtSonguoihientai.getText().trim());
        String tinhtrang = cbTTphong.getSelectedItem().toString();
        String mota = txtMoTa.getText().trim();

        ListPhong dsphong = new ListPhong(maphong, succhua, songuoihientai, tinhtrang, mota);
        if (DAOPhong.insertPhong(dsphong)) {
            JOptionPane.showMessageDialog(rootPane, "Thêm phòng thành công ");
            ClearForm();
            new QuanLyKyTucXa();
            this.dispose();

        } else {
            JOptionPane.showMessageDialog(rootPane, "Thêm phòng thất bại");
        }
    }
    

}
