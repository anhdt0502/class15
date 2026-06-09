package Illegal;
import java.util.Scanner;

public class Triangle {
    public static void checkTriangle(double a,
                                     double b,
                                     double c)
            throws IllegalTriangleException {

        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalTriangleException(
                    "Cạnh tam giác phải lớn hơn 0");
        }

        if (a + b <= c
                || a + c <= b
                || b + c <= a) {

            throw new IllegalTriangleException(
                    "Tổng hai cạnh phải lớn hơn cạnh còn lại");
        }

        System.out.println("Đây là tam giác hợp lệ");
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Nhập cạnh a: ");
            double a = Double.parseDouble(
                    scanner.nextLine());

            System.out.print("Nhập cạnh b: ");
            double b = Double.parseDouble(
                    scanner.nextLine());

            System.out.print("Nhập cạnh c: ");
            double c = Double.parseDouble(
                    scanner.nextLine());

            Triangle.checkTriangle(a, b, c);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Vui lòng nhập số hợp lệ!");

        } catch (IllegalTriangleException e) {

            System.out.println(
                    "Lỗi: " + e.getMessage());
        }
    }
}

