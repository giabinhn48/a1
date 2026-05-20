/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MyConnect;

/**
 *
 * @author leman
 */
public class ListPhong {

    String maPhong ;
    int sucChua;
    int soNguoiHienTai;
    String tinhTrang;
    String moTa;
    
    public ListPhong() {
        
    }

    public ListPhong(String maPhong, int sucChua, int soNguoiHienTai, String tinhTrang, String moTa) {
        this.maPhong = maPhong;
        this.sucChua = sucChua;
        this.soNguoiHienTai = soNguoiHienTai;
        this.tinhTrang = tinhTrang;
        this.moTa = moTa;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public int getSoNguoiHienTai() {
        return soNguoiHienTai;
    }

    public void setSoNguoiHienTai(int soNguoiHienTai) {
        this.soNguoiHienTai = soNguoiHienTai;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
}

