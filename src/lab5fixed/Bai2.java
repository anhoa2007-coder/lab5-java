package lab5fixed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai2 {
    public static void run(Scanner sc) {
        ArrayList<String> ds = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n--- MENU BÀI 2 ---");
            System.out.println("1. Nhập danh sách họ tên");
            System.out.println("2. Xuất danh sách");
            System.out.println("3. Xuất ngẫu nhiên");
            System.out.println("4. Sắp xếp giảm dần");
            System.out.println("5. Xóa theo tên");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Nhập số lượng: ");
                    int n = sc.nextInt(); sc.nextLine();
                    for(int i=0;i<n;i++) {
                        System.out.print("Tên " + (i+1) + ": ");
                        ds.add(sc.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("Danh sách:");
                    for(String s: ds) System.out.println(s);
                    break;
                case 3:
                    Collections.shuffle(ds);
                    System.out.println("Ngẫu nhiên:");
                    for(String s: ds) System.out.println(s);
                    break;
                case 4:
                    Collections.sort(ds, Collections.reverseOrder());
                    System.out.println("Sắp xếp giảm dần:");
                    for(String s: ds) System.out.println(s);
                    break;
                case 5:
                    System.out.print("Nhập tên cần xóa: ");
                    String ten = sc.nextLine();
                    if(ds.remove(ten)) System.out.println("Đã xóa " + ten);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 6:
                    System.out.println("Thoát Bài 2...");
                    break;
            }
        } while(choice != 6);
    }
}
