import java.util.Scanner;

public class Vabavalik {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Kes sa oled? ");
        String name = scanner.nextLine();    
        System.out.println("Tere " + name + "!" );
        scanner.close();
    }
}
