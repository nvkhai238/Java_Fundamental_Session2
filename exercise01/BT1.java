package session02.exercise01;
import java.util.Scanner;

public class BT1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();

            if (n <= 0) {
                System.out.println("Số nhập vào không hợp lệ");
            } else {
                int tong = 0;
                for (int i = 1; i <= n; i++) {
                    tong += i;
                }
                System.out.println("Tổng từ 1 đến " + n + " là: " + tong);
            }
        } else {
            System.out.println("Số nhập vào không hợp lệ");
        }

    }
}
