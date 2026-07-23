import java.util.Scanner;

public class thirdTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int userInput = scanner.nextInt();
        int counter = 1;
        int result = 0;

        while(counter <= userInput){
            if (counter % 3 == 0 || counter % 5 == 0){
                result += counter;
            }
            counter++;
        }

        System.out.println(result);
    }
}