package Lab1;

public class Loops {

    public static void run() {

        System.out.println("\n2.ЦИКЛЫ ");

        System.out.println("\n2.1 Цикл for:");

        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        System.out.println("Цикл while:");

        int i = 1;

        while (i <= 5) {

            System.out.print(i + " ");

            i++;
        }

        System.out.println();
        System.out.println("Цикл do...while:");

        i = 1;

        do {

            System.out.print(i + " ");

            i++;

        } while (i <= 5);

        System.out.println();

        System.out.println("\n2.2 continue и break:");

        for (i = 1; i <= 10; i++) {

            if (i == 3) {
                continue;
            }

            if (i == 8) {
                break;
            }

            System.out.print(i + " ");
        }

        System.out.println();

        System.out.println("\n2.3 Одномерный массив:");

        int[] array = {
                10,
                20,
                30,
                40,
                50
        };

        for (int element : array) {

            System.out.println("Элемент: " + element);
        }
    }
}