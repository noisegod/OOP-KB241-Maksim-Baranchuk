import java.util.Scanner;


class Guard {
    int secretPassword = 1234; // пароль
    int userAttempt;           // те, що введе користувач
}

public class task3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Guard agentCheck = new Guard();

        // Зчитуємо число з консолі і записуємо
        agentCheck.userAttempt = scan.nextInt();

        // Перевіряємо умови
        if (agentCheck.userAttempt == agentCheck.secretPassword) {
            System.out.println("Hello, Agent");
        } else {
            System.out.println("Access denied");
        }
        scan.close();
    }
}