public class Main3 {
    public static void main(String[] args) {
        //3 точки для вершин трикутника
        Point p1 = new Point(0, 0);
        Point p2 = new Point(0, 6);
        Point p3 = new Point(6, 0);

        //Об'єкт трикутника через наші точки
        Triangle tri = new Triangle(p1, p2, p3);

        //Перевіряємо площу
        System.out.println("Площа трикутника: " + tri.area());

        //перевіряємо центроїд
        Point center = tri.centroid();
        System.out.println("Центроїд: (" + center.x + ";" + center.y + ")");
    }
}
