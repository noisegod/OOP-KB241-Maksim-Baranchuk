import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //сканер для зчитування з клавіатури
        Scanner scan = new Scanner(System.in);
        //Зчитуємо дані для першої лінії (k1 та b1)
        int k1 = scan.nextInt();
        int b1 = scan.nextInt();
        Line line1 = new Line(k1, b1);
        // зчитуємо дані для другої лінії k2 та b2
        int k2 = scan.nextInt();
        int b2 = scan.nextInt();
        Line line2 = new Line(k2, b2);
        // шукаємо точку перетину
        Point result = line1.intersection(line2);
        // виводимо результат
        if (result != null) {
            System.out.println("(" + result.x + ";" + result.y + ")");
        } else {
            System.out.println("null");
        }
        scan.close();
    }
}
