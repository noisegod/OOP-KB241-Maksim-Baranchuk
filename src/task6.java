import java.util.Scanner;

class RestaurantBill {
    double totalAmount; // загальна сума рахунку
    int friendsCount;   // кількість друзів
    double partToPay;   // скільки має заплатити кожен
}

public class task6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //об'єкт для розрахунку чеку
        RestaurantBill bill = new RestaurantBill();

        //сума чеку та кількість друзів у поля об'єкта
        bill.totalAmount = scan.nextDouble();
        bill.friendsCount = scan.nextInt();

        // Перевірка
        if (bill.totalAmount < 0) {
            System.out.println("Сума рахунку не може бути від'ємною!");
        } else if (bill.friendsCount <= 0) {
            System.out.println("Кількість друзів має бути більшою за 0!");
        } else {
            // Рахуємо загальну суму з урахуванням 10% чайових і ділимо на друзів
            // 10% чайових - це сума рахунку помножена на 1.1
            bill.partToPay = (bill.totalAmount * 1.1) / bill.friendsCount;

            // Виводимо результат.
            // Якщо будуть копійки, виведе з копійками.
            System.out.println(bill.partToPay);
        }

        scan.close();
    }
}
