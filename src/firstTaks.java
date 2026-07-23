import java.util.Scanner;

public class firstTaks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число:");
        int userFactorial = scanner.nextInt();
        int result = 1;

        for (int i = 1; i <= userFactorial; i++ ) {
            result *= i;
        }

        System.out.println(result);
    }
}