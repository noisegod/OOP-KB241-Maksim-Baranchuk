public class Main2 {
    public static void main(String[] args) {
        //точки для першого відрізка
        Point p1 = new Point(0, 0);
        Point p2 = new Point(4, 4);
        Segment seg1 = new Segment(p1, p2);

        //для другого відрізка які його перетинають
        Point p3 = new Point(0, 4);
        Point p4 = new Point(4, 0);
        Segment seg2 = new Segment(p3, p4);

        //довжини
        System.out.println("Довжина 1: " + seg1.length());

        //середини
        Point mid = seg1.middle();
        System.out.println("Середина 1: (" + mid.x + ";" + mid.y + ")");

        //перетин відрізків
        Point inter = seg1.intersection(seg2);
        if (inter != null) {
            System.out.println("Точка перетину: (" + inter.x + ";" + inter.y + ")");
        } else {
            System.out.println("Відрізки не перетинаються");
        }
    }
}
