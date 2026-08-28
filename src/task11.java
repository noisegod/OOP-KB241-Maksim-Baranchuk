class ArrayCalculator {

    // Створюємо метод sum
    public int sum(int[] array) {
        //якщо масив дорівнює нулю (null) або він порожній
        if (array == null || array.length == 0) {
            return 0; //метод відразу повертає 0
        }

        int totalSum = 0; // тут будемо збирати суму парних чисел

        // Циклом пробігаємося по всьому масиву
        for (int i = 0; i < array.length; i++) {
            // Перевіряємо чи число є парним (ділиться на 2 без остачі)
            if (array[i] % 2 == 0) {
                totalSum += array[i]; // додаємо парне число до суми
            }
        }

        // Повертаємо підраховану суму
        return totalSum;
    }
}

public class task11 {
    public static void main(String[] args) {
        //масив чисел
        int[] myNumbers = {1, 2, 3, 4, 5, 6, 7};

        //об'єкт класу
        ArrayCalculator calc = new ArrayCalculator();

        // Викликаємо наш метод через об'єкт і передаємо туди масив
        int result = calc.sum(myNumbers);

        // Виводимо результат на екран
        System.out.println("Suma: " + result);
    }
}
