/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5fixed;

/**
 *
 * @author Expedition 33
 */
public class SanPham {
    private String ten;
    private double gia;

    // Constructor
    public SanPham(String ten, double gia) {
        this.ten = ten;
        this.gia = gia;
    }

    SanPham() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getter và Setter
    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    // Hiển thị thông tin sản phẩm
    public void xuat() {
        System.out.printf("Tên sản phẩm: %s - Giá: %.2f\n", ten, gia);
    }

    // So sánh theo giá (dùng cho Collections.sort)
    public static int compareByGiaDesc(SanPham sp1, SanPham sp2) {
        return Double.compare(sp2.getGia(), sp1.getGia()); // giảm dần
    }

    void nhapSanPham() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void xuatSanPham() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

