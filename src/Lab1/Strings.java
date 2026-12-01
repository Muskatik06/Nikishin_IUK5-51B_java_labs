package Lab1;

public class Strings {

    public static void run() {

        System.out.println("4.СТРОКИ");

        System.out.println("\n4.1 Работа со строками:");

        String text = "Java Programming";

        String replaced = text.replace("Java", "C++");

        System.out.println("Исходная строка: " + text);

        System.out.println("После замены: " + replaced);

        String stringWithSpaces = "   Hello Java   ";

        String trimmed = stringWithSpaces.trim();

        System.out.println("После обрезки: [" + trimmed + "]");

        String fruits = "Apple,Banana,Orange";

        String[] parts = fruits.split(",");

        System.out.println("После разделения:");

        for (String part : parts) {

            System.out.println(part);
        }

        System.out.println("\n4.2 Сравнение строк:");

        String str1 = new String("Hello");

        String str2 = new String("Hello");

        String str3 = "hello";

        System.out.println("str1 == str2: " + (str1 == str2));
        System.out.println("str1.equals(str2): " + str1.equals(str2));

        System.out.println("str1.equalsIgnoreCase(str3): " + str1.equalsIgnoreCase(str3));
        System.out.println("\n4.3 StringBuilder:");

        StringBuilder builder = new StringBuilder("Hello");

        builder.append(" Java");
        builder.append("!");

        System.out.println("После конкатенации: "+ builder);
        builder.delete(5, builder.length());

        System.out.println("После обрезки: " + builder);
        builder.append(" World");

        System.out.println("Итоговая строка: " + builder );
    }
}