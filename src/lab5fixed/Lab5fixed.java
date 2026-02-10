package lab5fixed;
import java.util.Scanner;

/**
 *
 * @author Expedition 33
 */
public class Lab5fixed {
    static void emlon(Scanner sc) {
        System.out.println("Nhấn Enter để tiếp tục...");
        sc.nextLine(); // đọc bỏ dòng thừa sau khi nhập số
        sc.nextLine(); // chờ người dùng bấm Enter
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // thêm Scanner
        int choice;
        do {
            System.out.println("=== MENU LAB 5 ===");
            System.out.println("1. Bài 1");
            System.out.println("2. Bài 2 - Danh sách họ tên");
            System.out.println("3. Bài 3 - Quản lý sản phẩm");
            System.out.println("4. Thoát");
            System.out.print("Mời chọn: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: 
                    Bai1.main(args);
                    emlon(sc);
                    break;
                case 2: 
                    Bai2.run(sc);
                    emlon(sc);
                    break;
                case 3: 
                    Bai3.main(args);
                    emlon(sc);
                    break;
                case 4:
                    System.out.println("exiting...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    emlon(sc);
                    break;
            }
        } while(choice != 4); // điều kiện thoát vòng lặp
    }
}
