// Абстрактний клас
public abstract class Figure {

    // Абстрактний метод підрахунку площі
    public abstract double getArea();

    // абстрактний метод пошуку центроїду
    public abstract Point centroid();

    // абстрактний метод toString для виводу кожної фігури
    @Override
    public abstract String toString();
}
