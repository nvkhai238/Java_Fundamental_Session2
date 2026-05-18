package session02.exercise04;

import java.util.Scanner;

public class BT4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int a = scanner.nextInt();

            if (scanner.hasNextInt()) {
                int b = scanner.nextInt();

                if (scanner.hasNextInt()) {
                    int c = scanner.nextInt();

                    if (a <= 0 || b <= 0 || c <= 0) {
                        System.out.println("Ba cạnh không tạo thành tam giác.");
                    } else if ((a + b > c) && (a + c > b) && (b + c > a)) {
                        if (a == b && b == c) {
                            System.out.println("Tam giác đều");
                        } else if (a == b || b == c || a == c) {
                            System.out.println("Tam giác cân");
                        } else if ((a * a == b * b + c * c) || (b * b == a * a + c * c) || (c * c == a * a + b * b)) {
                            System.out.println("Tam giác vuông");
                        } else {
                            System.out.println("Tam giác thường");
                        }
                    } else {
                        System.out.println("Ba cạnh không tạo thành tam giác.");
                    }

                } else {
                    System.out.println("Dữ liệu nhập vào không hợp lệ");
                }
            } else {
                System.out.println("Dữ liệu nhập vào không hợp lệ");
            }
        } else {
            System.out.println("Dữ liệu nhập vào không hợp lệ");
        }

        scanner.close();
    }
}