public class Main {
    public static void main(String[] args) {
        System.out.println("перевірка");

        // 1 створюємо першу історію та завершуємо її
        UserStory us1 = new UserStory(1, "Форма реєстрації", 5, null);
        us1.complete();
        System.out.println("Перша задача: " + us1);

        //2 створюємо баг до завершеної таски (має створитись успішно)
        Bug bug1 = Bug.createBug(2, "Додати пароль, що повторюється", 2, us1);
        System.out.println("Створений баг: " + bug1);

        //3 iсторія з залежністю
        UserStory us2 = new UserStory(3, "Об'єкт реєстрації користувача", 4, new UserStory[]{us1});

        //4 iніціалізація спринта (Час: 10, Макс. задач: 2)
        Sprint sprint = new Sprint(10, 2);

        System.out.println("Додаємо US2 в спринт: " + sprint.addUserStory(us2)); // true
        System.out.println("Додаємо bug1 в спринт: " + sprint.addBug(bug1)); // true

        //Перевірка перевищення ліміту задач
        UserStory us3 = new UserStory(4, "Профіль", 2, null);
        System.out.println("Спроба додати третю таску: " + sprint.addUserStory(us3)); // false (ліміт 2)

        //Вивод результатів
        System.out.println("\nЗагальний час спринта: " + sprint.getTotalEstimate() + " годин.");
        System.out.println("Список задач у спринті:");
        Ticket[] sprintTickets = sprint.getTickets();
        for (int i = 0; i < sprintTickets.length; i++) {
            System.out.println(" - " + sprintTickets[i]);
        }
    }
}
