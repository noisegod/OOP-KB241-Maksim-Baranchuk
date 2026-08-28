import java.util.Arrays;

class ArrayShifter {

    // Перший метод: зсув вправо строго на 1 позицію
    public void cycleSwap(int[] array) {
        // Якщо масив порожній або з 1 елемента, зсувати нічого не треба
        if (array == null || array.length <= 1) {
            return;
        }

        // запам'ятовуємо самий останній елемент масиву
        int lastElement = array[array.length - 1];

        // йдемо циклом з кінця масиву до початку і зсуваємо елементи вправо
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }

        // Ставимо колишній останній елемент на найперше місце
        array[0] = lastElement;
    }

    // Другий метод зсув вправо на задану кількість позицій
    public void cycleSwap(int[] array, int shift) {
        //запускаємо цикл, який викличе наш перший метод рівно shift разів!
        for (int i = 0; i < shift; i++) {
            cycleSwap(array);
        }
    }
}

public class task14 {
    public static void main(String[] args) {
        ArrayShifter shifter = new ArrayShifter();

        //перевірка зсуву на 1 позицію
        int[] array1 = {1, 3, 2, 7, 4};
        shifter.cycleSwap(array1);
        System.out.println("Зсув на 1: " + Arrays.toString(array1)); // Має бути [4, 1, 3, 2, 7]

        //перевірка зсуву на 3 позиції
        int[] array2 = {1, 3, 2, 7, 4};
        shifter.cycleSwap(array2, 3);
        System.out.println("Зсув на 3: " + Arrays.toString(array2)); // Має бути [2, 7, 4, 1, 3]
    }
}
