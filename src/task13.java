import java.util.Arrays;

class ArrayFilter {

    //приймає масив int[] та повертає його копію без локальних максимумів
    public int[] removeLocalMaxima(int[] array) {
        //тимчасовий логічний масив, де будемо відмічати, що видаляти
        boolean[] isMaximum = new boolean[array.length];
        int countToRemove = 0; // лічильник елементів, які треба видалити

        //перевірка найпершого елементу
        if (array[0] > array[1]) {
            isMaximum[0] = true;
            countToRemove++;
        }

        //Перевіряємо внутрішні елементи (від першого до передостаннього)
        for (int i = 1; i < array.length - 1; i++) {
            if (array[i] > array[i - 1] && array[i] > array[i + 1]) {
                isMaximum[i] = true;
                countToRemove++;
            }
        }

        //Перевіряємо самий останній елемент
        if (array[array.length - 1] > array[array.length - 2]) {
            isMaximum[array.length - 1] = true;
            countToRemove++;
        }
        //фінальний масив меншого розміру
        int[] result = new int[array.length - countToRemove];
        int index = 0; // індекс для заповнення нового масиву

        // Копіюємо тільки ті елементи, які не є локальними максимумами
        for (int i = 0; i < array.length; i++) {
            if (isMaximum[i] == false) {
                result[index] = array[i];
                index++;
            }
        }

        return result;
    }
}

public class task13 {
    public static void main(String[] args) {
        //масив
        int[] input = {18, 1, 3, 6, 7, -5};

        // створюємо об'єкт класу
        ArrayFilter filter = new ArrayFilter();

        // Викликаємо метод
        int[] output = filter.removeLocalMaxima(input);

        // виводимо результат
        System.out.println(Arrays.toString(output));
    }
}