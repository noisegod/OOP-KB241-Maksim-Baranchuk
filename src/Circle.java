public class Circle extends Figure {
    private Point center;
    private double radius;

    // конструктор приймає координати центру Point та радіус double
    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;

        // Перевірка на виродженість (радіус має бути більше нуля)
        if (radius <= 0) {
            System.out.println("Помилка: Коло вироджене (радіус повинен бути > 0)!");
        }
    }

    // площа кола за формулою П * R^2
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    //центроїд кола — це і є його власна точка центру
    @Override
    public Point centroid() {
        return center;
    }

    //вивод Circle[(x,y) Radius]
    @Override
    public String toString() {
        return "Коло (" + center.getX() + "," + center.getY() + ") " + radius + "]";
    }
}
