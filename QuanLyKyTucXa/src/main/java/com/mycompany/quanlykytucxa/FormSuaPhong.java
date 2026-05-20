/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlykytucxa;

import MyConnect.DAOPhong;
import MyConnect.ListPhong;
import java.awt.BorderLayout;
import java.awt.Color;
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
public class FormSuaPhong extends JFrame{
    private JLabel tieude;
    private JTextField txtMaPhong, txtSucChua, txtSonguoihientai;
    private JTextArea txtMoTa;
    private JButton btnSave, btnThoat;
    private JComboBox<String> cbTTphong;
    private QuanLyKyTucXa formchinh ;

    public FormSuaPhong(QuanLyKyTucXa formChinh,String maphong,int succhua,int songuoiht,String tinhtrang, String mota) {
        this.formchinh = formChinh;
        initFrame();
        txtMaPhong.setText(maphong);
        txtMaPhong.setEditable(false);
        txtSucChua.setText(String.valueOf(succhua));
        txtSonguoihientai.setText(String.valueOf(songuoiht));
        cbTTphong.setSelectedItem(tinhtrang);
        txtMoTa.setText(mota);
    }

    private void initFrame() {
        this.setTitle("Quản lý ký túc xá");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initFormSuaPhong();
        setVisible(true);
    }

    private void initFormSuaPhong() {
        JPanel formSuaphong = new JPanel(new BorderLayout(10, 10));
        formSuaphong.setBorder(new EmptyBorder(10, 20, 10, 20));

        tieude = new JLabel("Sửa phòng", JLabel.CENTER);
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
        btnSave= new JButton("Lưu");
        btnThoat = new JButton("Thoát");
        button.add(btnThoat);
        button.add(btnSave);

        formSuaphong.add(tieude, BorderLayout.NORTH);
        formSuaphong.add(inputPanel, BorderLayout.CENTER);
        formSuaphong.add(button, BorderLayout.SOUTH);
        this.add(formSuaphong);
        
        btnSave.addActionListener((e) -> CapnhatPhong());
        btnThoat.addActionListener((e) -> this.dispose());
    }
    private void CapnhatPhong() {
        ListPhong phong = new ListPhong(
        txtMaPhong.getText(),
        Integer.parseInt(txtSucChua.getText()),
        Integer.parseInt(txtSonguoihientai.getText()),
        cbTTphong.getSelectedItem().toString(),
                txtMoTa.getText()
    );
       if(DAOPhong.updatePhong(phong))
       {
           JOptionPane.showMessageDialog(rootPane, "Sửa thành công");
           new QuanLyKyTucXa();
           this.dispose();
       }else{
           JOptionPane.showMessageDialog(rootPane, "Sửa thất bại");
       }
    }
    private void LoadtinhtrangPhong() {
        cbTTphong.removeAllItems();
        cbTTphong.addItem("Trống");
        cbTTphong.addItem("Đầy");
        cbTTphong.addItem("Đang sửa");
    }

    
    
}
