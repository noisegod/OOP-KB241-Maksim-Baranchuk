import java.util.Scanner;

class Meeting {
    int count;       // кількість незнайомців
    String strangerName; // ім'я незнайомця
}

public class task4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //об'єкт зустрічі
        Meeting event = new Meeting();

        //кількість незнайомців у поле об'єкта
        event.count = scan.nextInt();

        // Перевірка на 0 та -значення
        if (event.count < 0) {
            System.out.println("Кількість не може бути від'ємною!");
        } else if (event.count == 0) {
            System.out.println("Немає незнайомців для зустрічі.");
        } else {
            scan.nextLine();

            for (int i = 0; i < event.count; i++) {
                // ім'я незнайомця в поле об'єкта
                event.strangerName = scan.nextLine();

                //привітання
                System.out.println("Hello, " + event.strangerName);
            }
        }

        scan.close();
    }
}
