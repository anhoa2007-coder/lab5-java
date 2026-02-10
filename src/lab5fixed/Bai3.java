package lab5fixed;
import java.util.*;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SanPham> dssp = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n--- MENU BÀI 3 ---");
            System.out.println("1. Nhập sản phẩm");
            System.out.println("2. Xuất danh sách");
            System.out.println("3. Sắp xếp giảm dần theo giá");
            System.out.println("4. Xóa theo tên");
            System.out.println("5. Tính giá trung bình");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt(); sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Tên: ");
                    String ten = sc.nextLine();
                    System.out.print("Giá: ");
                    double gia = sc.nextDouble(); sc.nextLine();
                    dssp.add(new SanPham(ten, gia));
                    break;
                case 2:
                    for(SanPham sp : dssp) sp.xuat();
                    break;
                case 3:
                    Collections.sort(dssp, SanPham::compareByGiaDesc);
                    System.out.println("Đã sắp xếp giảm dần.");
                    break;
                case 4:
                    System.out.print("Nhập tên cần xóa: ");
                    String tenXoa = sc.nextLine();
                    dssp.removeIf(sp -> sp.getTen().equalsIgnoreCase(tenXoa));
                    break;
                case 5:
                    double sum = 0;
                    for(SanPham sp : dssp) sum += sp.getGia();
                    System.out.println("Giá trung bình: " + (sum/dssp.size()));
                    break;
                case 6:
                    System.out.println("Thoát...");
                    break;
            }
        } while(choice != 6);
    }
}
