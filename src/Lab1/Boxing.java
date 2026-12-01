package Lab1;

public class Boxing {

    public static void run() {

        System.out.println("3.BOXING");

        int primitiveInt = 100;

        Integer objectInteger = primitiveInt;

        int unboxedInt = objectInteger;

        System.out.println("int: " + primitiveInt);

        System.out.println("Integer: " + objectInteger);

        System.out.println("Integer -> int: " + unboxedInt);

        boolean primitiveBoolean = true;

        Boolean objectBoolean = primitiveBoolean;

        boolean unboxedBoolean = objectBoolean;

        System.out.println("boolean: " + primitiveBoolean);

        System.out.println("Boolean: " + objectBoolean);

        System.out.println("Boolean -> boolean: " + unboxedBoolean);

        long primitiveLong = 100000L;

        Long objectLong = primitiveLong;

        long unboxedLong = objectLong;

        System.out.println("long: " + primitiveLong);

        System.out.println("Long: " + objectLong);

        System.out.println("Long -> long: " + unboxedLong);

        System.out.println("\nNullPointerException:");

        Integer nullInteger = null;

        try {

            int value = nullInteger;

            System.out.println(value);

        } catch (NullPointerException e) {

            System.out.println("Возник NullPointerException!");

            System.out.println("Причина: попытка распаковать null в int.");
        }
    }
}