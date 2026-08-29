public class Segment {
    public Point start;
    public Point end;
    // конструктор класу
    public Segment(Point start, Point end) {
        // Перевіряємо чи точки початку і кінця збігаються
        if (start.x == end.x && start.y == end.y) {
            // якщо точки однакові
            throw new IllegalArgumentException("точки збігаються!");
        }
        this.start = start;
        this.end = end;
    }

    //пошук довжини сегмента
    public double length() {
        // формула: корінь з ((x2-x1)^2 + (y2-y1)^2)
        return Math.sqrt(Math.pow(end.x - start.x, 2) + Math.pow(end.y - start.y, 2));
    }

    //пошук середньої точки
    public Point middle() {
        int midX = (start.x + end.x) / 2;
        int midY = (start.y + end.y) / 2;
        return new Point(midX, midY); // повертаємо нову точку
    }

    //пошук перетину поточного відрізка з іншим
    public Point intersection(Segment another) {
        // пошук перетину відрізків через визначники
        int x1 = this.start.x, y1 = this.start.y;
        int x2 = this.end.x, y2 = this.end.y;
        int x3 = another.start.x, y3 = another.start.y;
        int x4 = another.end.x, y4 = another.end.y;

        int d = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        // якщо знаменник d дорівнює 0, то відрізки паралельні або лежать на одній прямій
        if (d == 0) {
            return null;
        }

        // пошук параметрв t та u для перевірки, чи лежить точка на відрізках
        double t = (double) ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / d;
        double u = (double) ((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / d;

        // точка перетину лежить на обох відрізках тільки якщо t та u в межах від 0 до 1
        if (t >= 0 && t <= 1 && u >= 0 && u <= 1) {
            int intersectX = (int) (x1 + t * (x2 - x1));
            int intersectY = (int) (y1 + t * (y2 - y1));
            return new Point(intersectX, intersectY);
        }

        return null; // не перетинаються
    }
}
