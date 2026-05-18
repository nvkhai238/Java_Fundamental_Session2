package session02.exercise05;

import java.util.Scanner;

public class BT5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();

            if (n < 100 || n > 999) {
                System.out.println("Số nhập vào không hợp lệ");
            } else {
                int hundreds = n / 100;
                int tens = (n % 100) / 10;
                int units = n % 10;

                String ketQua = "";

                switch (hundreds) {
                    case 1: ketQua += "Một trăm"; break;
                    case 2: ketQua += "Hai trăm"; break;
                    case 3: ketQua += "Ba trăm"; break;
                    case 4: ketQua += "Bốn trăm"; break;
                    case 5: ketQua += "Năm trăm"; break;
                    case 6: ketQua += "Sáu trăm"; break;
                    case 7: ketQua += "Bảy trăm"; break;
                    case 8: ketQua += "Tám trăm"; break;
                    case 9: ketQua += "Chín trăm"; break;
                }

                if (tens == 0 && units != 0) {
                    ketQua += " lẻ";
                } else if (tens == 1) {
                    ketQua += " mười";
                } else if (tens > 1) {
                    switch (tens) {
                        case 2: ketQua += " hai mươi"; break;
                        case 3: ketQua += " ba mươi"; break;
                        case 4: ketQua += " bốn mươi"; break;
                        case 5: ketQua += " năm mươi"; break;
                        case 6: ketQua += " sáu mươi"; break;
                        case 7: ketQua += " bảy mươi"; break;
                        case 8: ketQua += " tám mươi"; break;
                        case 9: ketQua += " chín mươi"; break;
                    }
                }

                if (units != 0) {
                    if (units == 1 && tens > 1) {
                        ketQua += " mốt";
                    } else if (units == 5 && tens > 0) {
                        ketQua += " lăm";
                    } else {
                        switch (units) {
                            case 1: ketQua += " một"; break;
                            case 2: ketQua += " hai"; break;
                            case 3: ketQua += " ba"; break;
                            case 4: ketQua += " bốn"; break;
                            case 5: ketQua += " năm"; break;
                            case 6: ketQua += " sáu"; break;
                            case 7: ketQua += " bảy"; break;
                            case 8: ketQua += " tám"; break;
                            case 9: ketQua += " chín"; break;
                        }
                    }
                }

                System.out.println(ketQua);
            }
        } else {
            System.out.println("Số nhập vào không hợp lệ");
        }

        scanner.close();
    }
}