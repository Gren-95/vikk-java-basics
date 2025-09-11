import org.teavm.jso.JSBody;

/*
 * HelloWorld application compiled to WebAssembly using TeaVM
 * This demonstrates various Java data types and operations in WebAssembly
 */

public class HelloWorld {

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

    // JavaScript interop method to log to browser console
    @JSBody(params = {"message"}, script = "console.log(message);")
    public static native void log(String message);

    // JavaScript interop method to log numbers
    @JSBody(params = {"value"}, script = "console.log(value);")
    public static native void logNumber(double value);

    // JavaScript interop method to log booleans
    @JSBody(params = {"value"}, script = "console.log(value);")
    public static native void logBoolean(boolean value);

    public static void main(String[] args) {
        // Use browser console for output instead of System.out.println
        log("Hello, World!");
        logNumber(2*3);
        log(HelloWorld.greeting);
        logNumber(HelloWorld.randomNumber);
        logNumber(HelloWorld.pi);
        logBoolean(HelloWorld.isTrue);
        log(String.valueOf(HelloWorld.letter));
        logNumber(HelloWorld.numbers[2]);
        logNumber(HelloWorld.MAX_VALUE);

        logNumber(byteValue);
        double myDouble = byteValue; // Automatic casting: int to double
        logNumber(myDouble);
        
        logNumber(shortValue);
        logNumber(intValue);
        logNumber(longValue);
        logNumber(floatValue);
        logNumber(doubleValue);
        logBoolean(booleanValue);
        log(String.valueOf(charValue));
        log(stringValue);
        
        log("WebAssembly compilation successful!");
    }
}
