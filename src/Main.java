public class Main {

    public static void main(String[] args) {

        byte byteNumber = 100;
        short shortNumber = 1000;
        int intNumber = 10000;
        long longNumber = 100000L;
        float floatNumber = 10.5f;
        double doubleNumber = 20.99;
        char character = 'A';
        boolean isJava = true;
        String str = "строка";

        System.out.println(byteNumber);
        System.out.println(shortNumber);
        System.out.println(intNumber);
        System.out.println(longNumber);
        System.out.println(floatNumber);
        System.out.println(doubleNumber);
        System.out.println(character);
        System.out.println(isJava);
        System.out.println(str);


        hello("влад");
        System.out.println(isNegative(-10));
        printNumberSign(-5);
        printMultiplesOfThree();
    }

    public static void hello(String name) {
        System.out.println("привет, " + name + "!");
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printNumberSign(int number) {
        if (number > 0) {
            System.out.println("положительное");
        } else if (number < 0) {
            System.out.println("отрицательное");
        } else {
            System.out.println("число равно нулю");
        }
    }
    
    public static void printMultiplesOfThree() {
        for (int i = 1000; i >= 0; i--) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
}