import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayExample arrayExample = new ArrayExample();

        Integer[] arr = arrayExample.createRandom();

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Nhập chỉ số của phần tử bất kỳ: ");

            int index = scanner.nextInt();

            System.out.println("Giá trị phần tử có chỉ số "
                    + index + " là: "
                    + arr[index]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Chỉ số vượt quá giới hạn của mảng!");

        }
    }
}