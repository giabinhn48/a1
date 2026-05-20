package com.mycompany.quanlykytucxa;

import MyConnect.DAOPhong;
import MyConnect.ListPhong;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class QuanLyKyTucXa extends JFrame {

    private JTable tablePhong;
    private DefaultTableModel phongModel;
    private JTable tableSV;
    private JPanel contentPanel;
    private JButton btnPhong, btnSinhVien, btnPhanPhong, btnHoaDon, btnDangXuat;

    public QuanLyKyTucXa() {
        initFrame();
    }

    private void initFrame() {
        setTitle("Quản lý ký túc xá");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(Color.BLUE);
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // ===== TOOLBAR =====
        JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
        toolBar.setFloatable(false);
        toolBar.setPreferredSize(new Dimension(180, 0));

        Dimension btnSize = new Dimension(160, 45);
        btnPhong = new JButton("Quản lý phòng");
        btnSinhVien = new JButton("Quản lý sinh viên");
        btnPhanPhong = new JButton("Phân phòng");
        btnHoaDon = new JButton("Hóa đơn");
        btnDangXuat = new JButton("Đăng Xuất");

        btnPhong.setMaximumSize(btnSize);
        btnSinhVien.setMaximumSize(btnSize);
        btnPhanPhong.setMaximumSize(btnSize);
        btnHoaDon.setMaximumSize(btnSize);
        btnDangXuat.setMaximumSize(btnSize);

        toolBar.add(btnPhong);
        toolBar.add(btnSinhVien);
        toolBar.add(btnPhanPhong);
        toolBar.add(btnHoaDon);
        toolBar.add(btnDangXuat);

        mainPanel.add(toolBar, BorderLayout.WEST);

        // ===== CONTENT =====
        contentPanel = new JPanel(new BorderLayout());
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);

        // ===== SỰ KIỆN =====
        btnPhong.addActionListener(e -> showPhong());
        btnSinhVien.addActionListener(e -> showSinhVien());
        btnPhanPhong.addActionListener(e -> showPhanPhong());
        btnHoaDon.addActionListener(e -> showHoaDon());
        btnDangXuat.addActionListener((e) -> dangXuat());

        showPhong(); // hiển thị mặc định
    }

    // ===== QUẢN LÝ PHÒNG =====(Bắt đầu phần của Mạnh 
    private void showPhong() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(10, 10));

    // ===== TABLE PHÒNG =====
        String[] cols = {"Mã phòng", "Sức chứa","Số người ở hiện tại","Tình trạng", "Mô tả"};
        
        phongModel = new DefaultTableModel(cols,0);
        tablePhong = new JTable(phongModel );
        tablePhong.setRowHeight(25);
        JScrollPane tableScroll = new JScrollPane(tablePhong);
        tableScroll.setPreferredSize(new Dimension(0, 360));

        contentPanel.add(tableScroll, BorderLayout.NORTH);
         
        DAOPhong daoPhong = new DAOPhong(); 
        List<ListPhong> dsPhong = daoPhong.getAllPhong();
        for (ListPhong p : dsPhong)
        {
            Object[] thongtin = {
                p.getMaPhong(),
                p.getSucChua(),
                p.getSoNguoiHienTai(),
                p.getTinhTrang(),
                p.getMoTa(),
            } ;
            phongModel.addRow(thongtin);
        }
        
    // ===== BUTTON =====
        JPanel formPanel = new JPanel(new BorderLayout(10, 10));
        formPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        JPanel buttonPanel = new JPanel();
        Dimension bSize = new Dimension(100, 30);

        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");

        btnThem.setPreferredSize(bSize);
        btnSua.setPreferredSize(bSize);
        btnXoa.setPreferredSize(bSize);

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);

        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        contentPanel.add(formPanel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
        
        btnThem.addActionListener((e) -> themPhong());
        btnSua.addActionListener((e) -> suaPhong());
        btnXoa.addActionListener((e) -> xoaPhong());
        
    }
    
     private void themPhong() {
      new FormThemPhong();
      loadTablePhong();
    }

    private void suaPhong() {
        int dongchon = tablePhong.getSelectedRow();
        
        if (dongchon == -1)
        {
            JOptionPane.showMessageDialog(rootPane, "vui lòng chọn phòng cần sửa");
            return;
        }
        String maphong = tablePhong.getValueAt(dongchon,0).toString();
        int succhua = Integer.parseInt(tablePhong.getValueAt(dongchon, 1).toString());
        int songuoiht = Integer.parseInt(tablePhong.getValueAt(dongchon,2).toString());
        String tinhtrang = tablePhong.getValueAt(dongchon, 3).toString();
        String mota = tablePhong.getValueAt(dongchon,4).toString();
        
        new FormSuaPhong(this,maphong,succhua,songuoiht,tinhtrang,mota);
        loadTablePhong();
    }

    private void xoaPhong() {
       
        int dongchon = tablePhong.getSelectedRow();
        
        if (dongchon == -1)
        {
            JOptionPane.showMessageDialog(rootPane, "vui lòng chọn phòng cần sửa");
            return;
        }
        String maphong = tablePhong.getValueAt(dongchon,0).toString();
        int xacnhan = JOptionPane.showConfirmDialog(rootPane,
                "Bạn có chắc muốn xóa phòng "+maphong+"?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (xacnhan == JOptionPane.NO_OPTION)
        {
            return;
        }
        ListPhong phong = new ListPhong();
        if (DAOPhong.deletePhong(maphong))
        {
            JOptionPane.showMessageDialog(rootPane, "Đã xóa phòng "+maphong);
            loadTablePhong();
        }else 
        {
            JOptionPane.showMessageDialog(rootPane, "Xóa thất bại");
        }
    }
    private void loadTablePhong ()
    {
        phongModel.setRowCount(0);
        DAOPhong dao = new DAOPhong();
        List<ListPhong> dsPhong = dao.getAllPhong();

        for (ListPhong p : dsPhong) {
            phongModel.addRow(new Object[]{
                p.getMaPhong(),
                p.getSucChua(),
                p.getSoNguoiHienTai(),
                p.getTinhTrang(),
                p.getMoTa()
            });
        }
    }
    
    
    
//Hết phần của Mạnh 

    private void showSinhVien() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(10, 10));

        String[] cols = {"Mã SV", "Họ tên", "Giới tính", "Ngày sinh", "SĐT", "Quê quán"};
        Object[][] data = {
            {"SV01", "Lê Xuân Mạnh", "Nam", "2005-04-10", "0123456789", "Hưng Yên "}
        };

        tableSV = new JTable(new DefaultTableModel(data, cols));
        JScrollPane tableScroll = new JScrollPane(tableSV);
        tableScroll.setPreferredSize(new Dimension(0, 360));
        contentPanel.add(tableScroll, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel formPanel = new JPanel(new BorderLayout(10, 10));
        formPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtMaSV = new JTextField(15);
        JTextField txtHoTen = new JTextField(20);
        JRadioButton rdNam = new JRadioButton("Nam");
        JRadioButton rdNu = new JRadioButton("Nữ");
        ButtonGroup groupGioiTinh = new ButtonGroup();
        groupGioiTinh.add(rdNam);
        groupGioiTinh.add(rdNu);
        rdNam.setSelected(true);

        JPanel gioitinhPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        gioitinhPanel.add(rdNam);
        gioitinhPanel.add(rdNu);

        JTextField txtLop = new JTextField(15);
        JTextField txtSDT = new JTextField(15);
        JTextField txtQueQuan = new JTextField(20);

        // Mã SV
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Mã sinh viên:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        inputPanel.add(txtMaSV, gbc);

        // Họ tên
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        inputPanel.add(txtHoTen, gbc);

        // Giới tính
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Giới tính:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        inputPanel.add(gioitinhPanel, gbc);

        // Lớp
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Lớp:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        inputPanel.add(txtLop, gbc);

        // Số điện thoại
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        inputPanel.add(txtSDT, gbc);

        // Quê quán
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Quê quán:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        inputPanel.add(txtQueQuan, gbc);

        formPanel.add(inputPanel, BorderLayout.CENTER);

        // ===== BUTTON CRUD =====
        JPanel buttonPanel = new JPanel();
        Dimension btnSize = new Dimension(100, 30);

        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");

        btnThem.setPreferredSize(btnSize);
        btnSua.setPreferredSize(btnSize);
        btnXoa.setPreferredSize(btnSize);

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);

        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        contentPanel.add(formPanel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showPhanPhong() {
        contentPanel.removeAll();
        contentPanel.add(new JLabel("Giao diện phân phòng (chưa làm)", JLabel.CENTER));
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showHoaDon() {
        contentPanel.removeAll();
        contentPanel.add(new JLabel("Giao diện hóa đơn (chưa làm)", JLabel.CENTER));
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void dangXuat() {
            new Login();
            this.dispose();
    }

    public static void main(String[] args) {
        new QuanLyKyTucXa();
    }
}
