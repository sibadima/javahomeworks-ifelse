
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Введите год в формате yyyy: ");
            int year = sc.nextInt();
            int daysInYear = daysInYear(year);
            System.out.print("Введите количество дней: ");
            int days = sc.nextInt();
                if (daysInYear == days) {
                count++;
                } else {
                    System.out.println("Неправильно! В этом году " + daysInYear + " дней!");
                    System.out.println("Набрано очков: " + count);
                    break;
                }
        }

    }

    public static int daysInYear(int year){
        int days;
        if (year % 400 == 0) {
            days = 366;
        } else if (year % 4 == 0 && year % 100 != 0) {
            days = 366;
        } else {
            days = 365;
        }
        return days;
    }
}
