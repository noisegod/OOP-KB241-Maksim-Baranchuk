public class Ticket {
    private int id;
    private String name;
    private int estimate;
    private boolean isCompleted;

    // Конструктор базового класу
    public Ticket(int id, String name, int estimate) {
        this.id = id;
        this.name = name;
        this.estimate = estimate;
        this.isCompleted = false; // Новий тікет завжди незавершений
    }
    //повертає ідентифікатор ticket'у.
    public int getId() {
        return id;
    }
    // повертає ім'я ticket'у.
    public String getName() {
        return name;
    }
    //повертає оцінку ticket'у.
    public int getEstimate() {
        return estimate;
    }
    //повертає true, якщо ticket завершено, інакше — false.
    public boolean isCompleted() {
        return isCompleted;
    }

    // переводить ticket у завершений стан.
    public void complete() {
        this.isCompleted = true;
    }
}
