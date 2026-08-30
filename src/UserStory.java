public class UserStory extends Ticket {
    private UserStory[] dependencies;

    // Конструктор з масивом залежностей
    public UserStory(int id, String name, int estimate, UserStory[] dependencies) {
        super(id, name, estimate);
        if (dependencies != null) {
            this.dependencies = dependencies;
        } else {
            this.dependencies = new UserStory[0]; // Якщо null, робимо пустий масив
        }
    }

    // повертає масив залежностей
    public UserStory[] getDependencies() {
        return dependencies;
    }

    // перевизначений метод завершення
    @Override
    public void complete() {
        // перевіряємо, чи всі залежності завершені
        for (int i = 0; i < dependencies.length; i++) {
            if (!dependencies[i].isCompleted()) {
                return; // Якщо хоч одна незавершена, просто виходимо
            }
        }
        super.complete(); // Якщо все ок, завершуємо історію
    }

    // Формат виводу
    @Override
    public String toString() {
        return "[US " + getId() + "] " + getName();
    }
}
