import java.util.Scanner;

public class secondTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int userInput;

        do {
            System.out.print("Введите положительное число: ");
            userInput = scanner.nextInt();
            if (userInput < 0){
                System.out.println("Вы ввели отрицательное число :(");
            }
        } while (userInput < 0);

        System.out.println("Вы ввели положительное число :)");
    }
}
