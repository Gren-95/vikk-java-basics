// comment

/*
comment multiline
 
*/

class HelloWorld {

    public static String greeting = "Hello, World!";
    public static int randomNumber = 4;
    public static double pi = 3.14;
    public static boolean isTrue = true;
    public static char letter = 'A';
    public static int[] numbers = {1, 2, 3, 4, 5};
    public static final int MAX_VALUE = 100;

    public static byte byteValue = 127;
    public static short shortValue = 32767;
    public static int intValue = 2147483647;
    public static long longValue = 9223372036854775807L;
    public static float floatValue = 3.14f;
    public static double doubleValue = 3.14159;
    public static boolean booleanValue = true;
    public static char charValue = 'A';
    public static String stringValue = "Hello, World!";

    //public static var variable = 5;

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println(2*3);
        System.out.println(HelloWorld.greeting);
        System.out.println(HelloWorld.randomNumber);
        System.out.println(HelloWorld.pi);
        System.out.println(HelloWorld.isTrue);
        System.out.println(HelloWorld.letter);
        System.out.println(HelloWorld.numbers[2]);
        System.out.println(HelloWorld.MAX_VALUE);

        System.out.println(byteValue);
        double myDouble = byteValue; // Automatic casting: int to double
        System.out.println(myDouble);
        
        System.out.println(shortValue);
        System.out.println(intValue);
        System.out.println(longValue);
        System.out.println(floatValue);
        System.out.println(doubleValue);
        System.out.println(booleanValue);
        System.out.println(charValue);
        System.out.println(stringValue);
    }
}
