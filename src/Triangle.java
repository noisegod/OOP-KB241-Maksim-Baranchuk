public class Triangle {
    // три вершини трикутника
    public Point a;
    public Point b;
    public Point c;

    // конструктор класу
    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;

        //чи існує трикутник
        if (this.area() == 0) {
            throw new IllegalArgumentException("Трикутник не існує або вироджений!");
        }
    }

    //метод для обчислення площі трикутника
    public double area() {
        //формула площі за координатами вершин
        double formula = a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y);
        return Math.abs(formula) * 0.5;
    }

    //пошук центроїда трикутника
    public Point centroid() {
        // середнє арифметичне координат трьох точок
        int cenX = (a.x + b.x + c.x) / 3;
        int cenY = (a.y + b.y + c.y) / 3;
        return new Point(cenX, cenY);
    }
}
