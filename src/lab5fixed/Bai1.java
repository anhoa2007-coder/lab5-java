package lab5fixed;
import java.util.ArrayList;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();
        System.out.println("Nhập các số thực (nhập 0 để kết thúc):");
        double x;
        while(true) {
            x = sc.nextDouble();
            if(x == 0) break;
            list.add(x);
        }
        System.out.println("Danh sách số vừa nhập:");
        for(double d : list) {
            System.out.print(d + " ");
        }
        double sum = 0;
        for(double d : list) sum += d;
        System.out.println("\nTổng = " + sum);
    }
}
