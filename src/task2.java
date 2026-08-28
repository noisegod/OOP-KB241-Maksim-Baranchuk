import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //зчитуємо секунди
        int vsohoSec = scan.nextInt();

        // вираховуємо години, хвилини і секунди
        int h = vsohoSec / 3600;
        int m = (vsohoSec % 3600) / 60;
        int s = vsohoSec % 60;

        //якщо хвилин або секунд менше 10, то додаємо ноль попереду
        String stringM = "";
        if (m < 10) {
            stringM = "0" + m;
        } else {
            stringM = "" + m;
        }

        String stringS = "";
        if (s < 10) {
            stringS = "0" + s;
        } else {
            stringS = "" + s;
        }

        // виводимо результат на екран
        System.out.println(h + ":" + stringM + ":" + stringS);

        scan.close();
    }
}
