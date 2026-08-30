public class Sprint {
    private int capacity;
    private int ticketsLimit;
    private Ticket[] tickets;
    private int ticketsCount;

    // конструктор спринта
    public Sprint(int capacity, int ticketsLimit) {
        this.capacity = capacity;
        this.ticketsLimit = ticketsLimit;
        this.tickets = new Ticket[ticketsLimit]; // Масив фіксованого розміру
        this.ticketsCount = 0;
    }

    // Метод додавання UserStory
    public boolean addUserStory(UserStory userStory) {
        if (userStory == null || userStory.isCompleted()) {
            return false;
        }
        return addTicket(userStory);
    }

    // метод додавання бага
    public boolean addBug(Bug bugReport) {
        if (bugReport == null || bugReport.isCompleted()) {
            return false;
        }
        return addTicket(bugReport);
    }

    // спільна логіка додавання тікетів
    private boolean addTicket(Ticket ticket) {
        // перевірка ліміту кількості задач
        if (ticketsCount >= ticketsLimit) {
            return false;
        }
        // перевірка ліміту часу спринта
        if (getTotalEstimate() + ticket.getEstimate() > capacity) {
            return false;
        }

        tickets[ticketsCount] = ticket; // запис в масив
        ticketsCount++;
        return true;
    }

    // повертає масив прийнятих тікетів
    public Ticket[] getTickets() {
        // Створюємо масив тільки з доданими елементами
        Ticket[] result = new Ticket[ticketsCount];
        for (int i = 0; i < ticketsCount; i++) {
            result[i] = tickets[i];
        }
        return result;
    }

    // рахує загальний час усіх задач у спринті
    public int getTotalEstimate() {
        int sum = 0;
        for (int i = 0; i < ticketsCount; i++) {
            sum += tickets[i].getEstimate();
        }
        return sum;
    }
}
