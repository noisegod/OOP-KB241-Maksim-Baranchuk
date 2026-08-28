import java.util.Scanner;


class QuadraticEquation {
    double a;
    double b;
    double c;
    double d; //дискримінант
}

public class task9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //об'єкт рівняння
        QuadraticEquation eq = new QuadraticEquation();

        // Зчитуємо три числа (коефіцієнти a, b, c)
        eq.a = scan.nextDouble();
        eq.b = scan.nextDouble();
        eq.c = scan.nextDouble();

        //дискримінант
        eq.d = (eq.b * eq.b) - (4 * eq.a * eq.c);

        // Перевіряємо умови залежно від дискримінанту
        if (eq.d < 0) {
            // якщо дискримінант менший за нуль - коренів немає
            System.out.println("no roots");
        }
        else if (eq.d == 0) {
            // якщо дорівнює нулю - один корінь
            double x = -eq.b / (2 * eq.a);
            System.out.println(x);
        }
        else {
            // якщо більший за нуль - два корені
            // Math.sqrt() - це функція для пошуку квадратного кореня
            double x1 = (-eq.b - Math.sqrt(eq.d)) / (2 * eq.a);
            double x2 = (-eq.b + Math.sqrt(eq.d)) / (2 * eq.a);

            // Виводимо обидва корені
            System.out.println(x1 + " " + x2);
        }

        scan.close();
    }
}
