import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Who would you like to greet? ");
        String name = scanner.nextLine();
        
        System.out.println("Hello " + name + "! Welcome to the Greeting app!");
        System.out.println("This is a greeting from your Greeting application.");
        
        scanner.close();
    }
}