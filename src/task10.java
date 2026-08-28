class Array {

    public int max(int[] array) {
        // Беремо найперше число з масиву за початковий максимум
        int maxVal = array[0];

        // Циклом пробігаємося по всьому масиву
        for (int i = 0; i < array.length; i++) {
            // Якщо знайшли число більше за наш максимум - оновлюємо його
            if (array[i] > maxVal) {
                maxVal = array[i];
            }
        }

        // Повертаємо знайдене максимальне значення
        return maxVal;
    }
}

public class task10 {
    public static void main(String[] args) {
        // масив чисел
        int[] myNumbers = {3, 5, 9, 1, 4, 8};

        //об'єкт нашого класу
        Array helper = new Array();

        // Викликаємо метод через об'єкт і передаємо туди масив
        int result = helper.max(myNumbers);

        // Виводимо результат на екран
        System.out.println("Max element is: " + result);
    }
}
