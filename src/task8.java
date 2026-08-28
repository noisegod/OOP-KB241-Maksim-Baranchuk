import java.util.Scanner;

class AverageCalculator {
    int currentNumber; // поточне число, яке ввів користувач
    int sum = 0;       // сума всіх чисел
    int count = 0;     // кількість введених чисел
}

public class task8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Створюємо об'єкт для розрахунків
        AverageCalculator calc = new AverageCalculator();

        // Зчитуємо найперше число
        calc.currentNumber = scan.nextInt();

        // Цикл працює, поки користувач не введе 0
        while (calc.currentNumber != 0) {
            calc.sum += calc.currentNumber; // додаємо число до суми
            calc.count++;                  // збільшуємо лічильник кількості на 1

            // Зчитуємо наступне число
            calc.currentNumber = scan.nextInt();
        }

        // Коли цикл зупинився (0), рахуємо середнє значення.
        // Ділимо суму на кількість.
        int average = calc.sum / calc.count;

        //результат
        System.out.println(average);

        scan.close();
    }
}
