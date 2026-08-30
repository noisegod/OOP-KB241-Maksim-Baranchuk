public class Triangle extends Figure {
    private Point a, b, c;

    // конструктор приймає три вершини
    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;

        // перевірка на виродженість (площа не повинна бути 0)
        if (getArea() <= 0.0001) {
            System.out.println("Помилка, точки лежать на одній прямій!");
        }
    }

    // Площа за формулою Герона або через координати
    @Override
    public double getArea() {
        return Math.abs((a.getX() * (b.getY() - c.getY()) +
                b.getX() * (c.getY() - a.getY()) +
                c.getX() * (a.getY() - b.getY())) / 2.0);
    }

    // Центроїд трикутника (середнє арифметичне його координат)
    @Override
    public Point centroid() {
        double cx = (a.getX() + b.getX() + c.getX()) / 3.0;
        double cy = (a.getY() + b.getY() + c.getY()) / 3.0;
        return new Point(cx, cy);
    }

    //вивод Triangle[A(x,y) B(x,y) C(x,y)]
    @Override
    public String toString() {
        return "Трикутник A(" + a.getX() + "," + a.getY() + ") " +
                "B(" + b.getX() + "," + b.getY() + ") " +
                "C(" + c.getX() + "," + c.getY() + ")]";
    }
}
