public class Line {
    // коефіцієнти прямої y = kx + b
    public int k;
    public int b;

    // конструктор для створення лінії через new Line(k, b)
    public Line(int k, int b) {
        this.k = k;
        this.b = b;
    }

    // метод пошуку перетину з іншою лінією
    public Point intersection(Line other) {
        // якщо коефіцієнти k однакові лінії паралельні або збігаються
        if (this.k == other.k) {
            return null; //
        }
        // рахуємо координату X формула (b2 - b1)/(k1 - k2)
        int x = (other.b - this.b) / (this.k - other.k);

        // рахуємо координату Y, підставивши X у рівняння першої прямої
        int y = this.k * x + this.b;

        // повертаємо створений об'єкт точки перетину
        return new Point(x, y);
    }
}
