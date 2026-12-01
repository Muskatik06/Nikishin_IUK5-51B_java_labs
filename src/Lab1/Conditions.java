package Lab1;

public class Conditions {

    public static void run() {

        System.out.println("1.1 Условия");

        int a = 10;
        int b = 5;
        int c = 3;
        int d = 2;

        if (a > b || a < b) {
            System.out.println("Два операнда: условие ИЛИ выполнено");
        } else {
            System.out.println("Условие не выполнено");
        }

        if (a > b && b > c || c < d) {
            System.out.println("Три операнда: условие выполнено");
        } else {
            System.out.println("Условие не выполнено");
        }

        if (a > b && b > c || c > d && a > d) {
            System.out.println("Четыре операнда: условие выполнено");
        } else {
            System.out.println("Условие не выполнено");
        }
        System.out.println("\n 1.2 switch / case:");

        int day = 1;

        switch (day) {
            case 1:
                System.out.println("Понедельник");
                break;
            case 2:
                System.out.println("Вторник");
                break;
            case 3:
                System.out.println("Среда");
                break;
            case 4:
                System.out.println("Четверг");
                break;
            case 5:
                System.out.println("Пятница");
                break;
            default:
                System.out.println("Такого дня нет");
        }
        System.out.println("\n1.3 Тернарный оператор:");

        int age = 15;

        String result = age >= 18
                ? "Совершеннолетний"
                : "Несовершеннолетний";

        System.out.println(result);
    }
}