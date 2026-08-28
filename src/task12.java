class ArrayChecker {

    // Метод повертає масив boolean[] та приймає масив int[]
    public boolean[] getSumCheckArray(int[] array) {
        //новий масив такого ж розміру, як і вхідний
        boolean[] result = new boolean[array.length];

        // Перші два елементи завжди false за умовою задачі
        result[0] = false;
        result[1] = false;

        // Цикл стартує з третього елемента, щоб було з чим порівнювати
        for (int i = 2; i < array.length; i++) {
            // Перевіряємо, чи поточний елемент дорівнює сумі двох попередніх
            if (array[i] == array[i - 1] + array[i - 2]) {
                result[i] = true;
            }
            else {
                result[i] = false;
            }
        }

        // Повертаємо масив
        return result;
    }
}

public class task12 {
    public static void main(String[] args) {
        // масив
        int[] input = {1, -1, 0, 4, 6, 10, 15, 25};

        //об'єкт класу
        ArrayChecker checker = new ArrayChecker();

        // Викликаємо метод
        boolean[] output = checker.getSumCheckArray(input);

        // Виводимо результат
        System.out.print("[");
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i]);
            if (i < output.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
