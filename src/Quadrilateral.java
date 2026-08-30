public class Quadrilateral extends Figure {
    private Point a, b, c, d;

    // конструктор приймає чотири вершини
    public Quadrilateral(Point a, Point b, Point c, Point d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;

        // перевірка на виродженість (площа не повинна бути 0)
        if (getArea() <= 0.0001) {
            System.out.println("Помилка: Чотирикутник вироджений!");
        }
    }

    // площа опуклого чотирикутника
    @Override
    public double getArea() {
        double area1 = Math.abs((a.getX() * (b.getY() - c.getY()) + b.getX() * (c.getY() - a.getY()) + c.getX() * (a.getY() - b.getY())) / 2.0);
        double area2 = Math.abs((a.getX() * (c.getY() - d.getY()) + c.getX() * (d.getY() - a.getY()) + d.getX() * (a.getY() - c.getY())) / 2.0);
        return area1 + area2;
    }
    //центроїд для простого чотирикутника (середнє арифметичне вершин)
    @Override
    public Point centroid() {
        double cx = (a.getX() + b.getX() + c.getX() + d.getX()) / 4.0;
        double cy = (a.getY() + b.getY() + c.getY() + d.getY()) / 4.0;
        return new Point(cx, cy);
    }

    //вивод Quadrilateral[A(x,y) B(x,y) C(x,y) D(x,y)]
    @Override
    public String toString() {
        return "чотирикутник A(" + a.getX() + "," + a.getY() + ") " +
                "B(" + b.getX() + "," + b.getY() + ") " +
                "C(" + c.getX() + "," + c.getY() + ") " +
                "D(" + d.getX() + "," + d.getY() + ")]";
    }
}
