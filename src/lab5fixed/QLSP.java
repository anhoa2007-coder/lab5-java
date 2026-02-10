/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5fixed;

/**
 *
 * @author Expedition 33
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class QLSP {
    ArrayList<SanPham> dssp = new ArrayList<>();

    public void nhapDanhSachSanPham() {
        Scanner sr = new Scanner(System.in);
        System.out.print("Nhập số sản phẩm: ");
        int n = sr.nextInt();
        sr.nextLine(); // clear buffer
        for (int i = 0; i < n; i++) {
            System.out.println("Sản phẩm thứ " + (i + 1) + ":");
            SanPham sp = new SanPham();
            sp.nhapSanPham();
            dssp.add(sp);
        }
    }

    public void xuatDanhSach() {
        System.out.println("Danh sách sản phẩm:");
        for (SanPham sp : dssp) {
            sp.xuatSanPham();
        }
    }

    public void sapXepGiamGia() {
        Collections.sort(dssp, new Comparator<SanPham>() {
            public int compare(SanPham a, SanPham b) {
                return Double.compare(b.getGia(), a.getGia());
            }
        });
        System.out.println("Đã sắp xếp giảm dần theo giá.");
    }

    public void xoaTheoTen(String ten) {
        boolean found = false;
        for (int i = 0; i < dssp.size(); i++) {
            if (dssp.get(i).getTen().equalsIgnoreCase(ten)) {
                dssp.remove(i);
                found = true;
                System.out.println("Đã xóa sản phẩm: " + ten);
                break;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm có tên: " + ten);
        }
    }

    public void tinhGiaTrungBinh() {
        if (dssp.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        double tong = 0;
        for (SanPham sp : dssp) {
            tong += sp.getGia();
        }
        System.out.printf("Giá trung bình: %.2f\n", tong / dssp.size());
    }
}

