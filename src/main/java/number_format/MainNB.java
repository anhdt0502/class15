package number_format;

import java.util.Scanner;

public class MainNB {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CalculationExample example =
                new CalculationExample();

        try {

            System.out.print("Nhập x: ");
            String xStr = scanner.nextLine();

            System.out.print("Nhập y: ");
            String yStr = scanner.nextLine();

            int x = Integer.parseInt(xStr);
            int y = Integer.parseInt(yStr);

            example.calc(x, y);

        } catch (NumberFormatException e) {

            System.out.println("Vui lòng nhập số nguyên!");

        } catch (ArithmeticException e) {

            System.out.println("Không thể chia cho 0!");

        }
    }
}