import java.util.Scanner;

// Простий клас для збереження параметрів подорожі равлика
class SnailProgress {
    int a;        // підйом за день
    int b;        // спуск за ніч
    int h;        // висота дерева
    int currentHeight = 0; // поточна висота равлика
    int days = 0;          // лічильник днів
}

public class task5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // об'єкт для равлика
        SnailProgress snail = new SnailProgress();

        // дані рядково в поля об'єкта
        snail.a = scan.nextInt();
        snail.b = scan.nextInt();
        snail.h = scan.nextInt();

        // Перевірка на неможливість підйому:
        // Якщо підйом менший або дорівнює спуску, і ми не дістаємо до вершини за 1 день
        if (snail.a <= snail.b && snail.a < snail.h) {
            System.out.println("Impossible");
        } else {
            //цикл, поки поточна висота менша за висоту дерева
            while (snail.currentHeight < snail.h) {
                snail.days++; // почався новий день
                snail.currentHeight += snail.a; // равлик повзе вгору вдень

                //якщо вже на вершині, цикл треба зупинити (вночі не сповзаємо)
                if (snail.currentHeight >= snail.h) {
                    break;
                }

                snail.currentHeight -= snail.b; // якщо не на вершині, сповзаємо вночі
            }

            // Виводимо кількість днів
            System.out.println(snail.days);
        }

        scan.close();
    }
}
