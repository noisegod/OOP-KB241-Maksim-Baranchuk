import java.util.Scanner;

class MaxFinder {
    int currentNumber; //число яке ввів користувач
    int max;            // тут будемо зберігати найбільше число
}

public class task7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Створюємо об'єкт для пошуку максимуму
        MaxFinder finder = new MaxFinder();

        // Зчитуємо найперше число з послідовності
        finder.currentNumber = scan.nextInt();

        // робимо його початковим максимумом
        finder.max = finder.currentNumber;

        // Запускаємо цикл, який працює, поки користувач не введе 0
        while (finder.currentNumber != 0) {

            // Якщо поточне число більше за наш максимум, оновлюємо його
            if (finder.currentNumber > finder.max) {
                finder.max = finder.currentNumber;
            }

            // Зчитуємо наступне число для нової перевірки на колі циклу
            finder.currentNumber = scan.nextInt();
        }

        // Коли зустріли 0, цикл зупинився — виводимо фінальний максимум
        System.out.println(finder.max);

        scan.close();
    }
}
