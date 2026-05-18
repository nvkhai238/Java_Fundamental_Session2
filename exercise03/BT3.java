package session02.exercise03;

import java.util.Scanner;

public class BT3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int soGoc = n;

            if (n < 0) {
                n = -n;
            }

            int tong = 0;
            if (n == 0) {
                tong = 0;
            } else {
                while (n > 0) {
                    tong += n % 10;
                    n = n / 10;
                }
            }

            System.out.println("Tổng các chữ số của số " + soGoc + " là: " + tong);
        } else {
            System.out.println("Số nhập vào không hợp lệ");
        }

        scanner.close();
    }
}