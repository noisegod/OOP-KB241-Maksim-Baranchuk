public class Bug extends Ticket {
    private UserStory userStory;

    // приватний конструктор
    private Bug(int id, String name, int estimate, UserStory userStory) {
        super(id, name, estimate);
        this.userStory = userStory;
    }

    // статичний метод для створення багів з перевiркою
    public static Bug createBug(int id, String name, int estimate, UserStory userStory) {
        if (userStory == null || !userStory.isCompleted()) {
            return null; // Повертає null, якщо історія не готова або null
        }
        return new Bug(id, name, estimate, userStory);
    }

    // формат виводу
    @Override
    public String toString() {
        return "[Bug " + getId() + "] " + userStory.getName() + ": " + getName();
    }
}
