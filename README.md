Для удобства проверки ДЗ добавлю его в файл readme, сами файлы с заданием лежат в папке src Самостоятельная работа выполнена в виде проекта, в котором классы выступают первым, вторым и третьим заданием соответственно

Задание 1 Напишите программу, которая вычисляет факториал заданного целого числа с помощью цикла for. Факториал числа n обозначается как n! и равен произведению всех целых чисел от 1 до n. Например, 5! = 5 * 4 * 3 * 2 * 1 = 120

Решение:

```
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
```

Задание 2 Напишите программу, которая запрашивает у пользователя ввод числа до тех пор, пока он не введет положительное число. Используйте цикл do-while

Решение:

```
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

```

Задание 3 Напишите программу, которая считает сумму всех чисел от 1 до заданного числа N с использованием цикла while. сумму только для чисел, которые делятся на 3 или 5 без остатка

Решение:

```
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
```