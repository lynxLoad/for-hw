//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println();

        // Задача 1
        System.out.println("ЗАДАЧА 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 2
        System.out.println("ЗАДАЧА 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 3
        System.out.println("ЗАДАЧА 3");
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 4
        System.out.println("ЗАДАЧА 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 5
        System.out.println("ЗАДАЧА 5");
        for (int y = 1904; y <= 2096; y += 4) {
            System.out.println(y + " год является високосным");
        }
        System.out.println("-------------------------------");

        // Задача 6
        System.out.println("ЗАДАЧА 6");
        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 7
        System.out.println("ЗАДАЧА 7");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }
        System.out.println("-------------------------------");

        // Задача 8
        System.out.println("ЗАДАЧА 8");
        for (int i = 1; i <= 12; i++) {
            System.out.println("Месяц " + i + " сумма накоплений равна " + i * 29000);
        }
        System.out.println("-------------------------------");

        // Задача 9
        System.out.println("ЗАДАЧА 9");
        double totalSavings = 0;
        for (double i = 1; i <= 12; i += 1) {
            totalSavings += 29000;
            totalSavings *= 1.01;

            System.out.println("Месяц " + i + " сумма накоплений равна " + (int) totalSavings);
        }
        System.out.println("-------------------------------");

        // Задача 10
        System.out.println("ЗАДАЧА 10");
        for (int i = 1; i <= 10; i += 1) {
            System.out.println("2*" + i + "=" + i * 2);
        }
    }
}