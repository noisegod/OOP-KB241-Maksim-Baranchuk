import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // сканер для ввода з консолi
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ввод користувача");

        // ввод для трикутника
        System.out.println("\nСтворення трикутника");
        System.out.print("Введіть x та y для першої вершини (через пробіл): ");
        Point tA = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть x та y для другої вершини (через пробіл): ");
        Point tB = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть x та y для третьої вершини (через пробіл): ");
        Point tC = new Point(scanner.nextDouble(), scanner.nextDouble());

        Triangle triangle = new Triangle(tA, tB, tC);

        // ввод для кола
        System.out.println("\nСтворення кола");
        System.out.print("Введіть x та y для центру кола (через пробіл): ");
        Point center = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть радіус кола: ");
        double radius = scanner.nextDouble();

        Circle circle = new Circle(center, radius);

        //ввод для 4 кутника
        System.out.println("\nСтворення чотирикутника");
        System.out.print("Введіть x та y для першої вершини (через пробіл): ");
        Point qA = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть x та y для другої вершини (через пробіл): ");
        Point qB = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть x та y для третьої вершини (через пробіл): ");
        Point qC = new Point(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Введіть x та y для четвертої вершини (через пробіл): ");
        Point qD = new Point(scanner.nextDouble(), scanner.nextDouble());

        Quadrilateral quad = new Quadrilateral(qA, qB, qC, qD);

        //результати
        Figure[] figures = new Figure[]{triangle, circle, quad};

        System.out.println("\nРЕЗУЛЬТАТИ");
        for (int i = 0; i < figures.length; i++) {
            System.out.println("\nФігура: " + figures[i]);
            System.out.println("Площа: " + figures[i].getArea());
            Point c = figures[i].centroid();
            System.out.println("Центроїд: (" + c.getX() + ", " + c.getY() + ")");
        }

        // Закрываем сканер
        scanner.close();
    }
}
