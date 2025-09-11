import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println("Toetatud tehtemärgid: +,-,*,/ . Väljumiseks kirjuta exit");
        System.out.println("Sisestage murrud kujul: 3/4, 1 3/4 või täisarvud: 5");

        try (Scanner scanner = new Scanner(System.in)) {
            while(true){
                System.out.print("\n Sisestage esimene arv: ");
                String input = scanner.nextLine();
                if(input.equalsIgnoreCase("exit")){System.out.println("Head aega!");break;}
                final Fraction num1 = Fraction.parseFraction(input);
                
                System.out.print("Sisestage tehtemärk (+,-,*,/): ");
                String operation = scanner.nextLine();
                if(operation.equalsIgnoreCase("exit")){System.out.println("Head aega!");break;}

                System.out.print("\n Sisestage teine arv: ");
                input = scanner.nextLine();				
                if(input.equalsIgnoreCase("exit")){System.out.println("Head aega!");break;}
                Fraction num2 = Fraction.parseFraction(input);

                Fraction result = calc.calculate(num1,num2,operation);
                System.out.println("Tulemus: " + result.toMixedNumber() + " (kümnendkohana: " + result.toDecimal() + ")");
           } 
        } catch (NumberFormatException e) {
            System.out.print("\n Palun sisestage korrektne arv (näiteks: 3/4, 1 3/4, 5)");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.print("\n Viga: " + e.getMessage());
        }
    }

    public Fraction calculate(Fraction num1, Fraction num2, String operation) {
        return switch (operation) {
            case "+" -> Fraction.add(num1, num2);
            case "-" -> Fraction.subtract(num1, num2);
            case "*" -> Fraction.multiply(num1, num2);
            case "/" -> Fraction.divide(num1, num2);
            default -> throw new IllegalArgumentException("Tundmatu tehtemärk: " + operation);
        };
    }

}

class Fraction {
    private int numerator;
    private int denominator;
    
    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;
        simplify();
    }
    
    public Fraction(int wholeNumber) {
        this.numerator = wholeNumber;
        this.denominator = 1;
    }
    
    // Parse fraction from string like "3/4" or "1 3/4"
    public static Fraction parseFraction(String input) {
        input = input.trim();
        
        // Handle mixed numbers like "1 3/4"
        if (input.contains(" ")) {
            String[] parts = input.split(" ");
            if (parts.length == 2) {
                int wholePart = Integer.parseInt(parts[0]);
                Fraction fractionalPart = parseSimpleFraction(parts[1]);
                return add(new Fraction(wholePart), fractionalPart);
            }
        }
        
        // Handle simple fractions like "3/4"
        if (input.contains("/")) {
            return parseSimpleFraction(input);
        }
        
        // Handle whole numbers
        return new Fraction(Integer.parseInt(input));
    }
    
    private static Fraction parseSimpleFraction(String input) {
        String[] parts = input.split("/");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid fraction format: " + input);
        }
        int num = Integer.parseInt(parts[0]);
        int den = Integer.parseInt(parts[1]);
        return new Fraction(num, den);
    }
    
    // Greatest Common Divisor
    private static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    // Simplify the fraction
    private void simplify() {
        int gcd = gcd(numerator, denominator);
        numerator /= gcd;
        denominator /= gcd;
        
        // Ensure denominator is positive
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }
    
    // Arithmetic operations
    public static Fraction add(Fraction a, Fraction b) {
        int newNum = a.numerator * b.denominator + b.numerator * a.denominator;
        int newDen = a.denominator * b.denominator;
        return new Fraction(newNum, newDen);
    }
    
    public static Fraction subtract(Fraction a, Fraction b) {
        int newNum = a.numerator * b.denominator - b.numerator * a.denominator;
        int newDen = a.denominator * b.denominator;
        return new Fraction(newNum, newDen);
    }
    
    public static Fraction multiply(Fraction a, Fraction b) {
        return new Fraction(a.numerator * b.numerator, a.denominator * b.denominator);
    }
    
    public static Fraction divide(Fraction a, Fraction b) {
        if (b.numerator == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return new Fraction(a.numerator * b.denominator, a.denominator * b.numerator);
    }
    
    // Convert to decimal
    public double toDecimal() {
        return (double) numerator / denominator;
    }
    
    // Check if it's a whole number
    public boolean isWholeNumber() {
        return denominator == 1;
    }
    
    // Get mixed number representation
    public String toMixedNumber() {
        if (Math.abs(numerator) < denominator) {
            return toString();
        }
        
        int wholePart = numerator / denominator;
        int remainder = Math.abs(numerator % denominator);
        
        if (remainder == 0) {
            return String.valueOf(wholePart);
        }
        
        return wholePart + " " + remainder + "/" + denominator;
    }
    
    @Override
    public String toString() {
        if (denominator == 1) {
            return String.valueOf(numerator);
        }
        return numerator + "/" + denominator;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fraction fraction = (Fraction) obj;
        return numerator == fraction.numerator && denominator == fraction.denominator;
    }
    
    @Override
    public int hashCode() {
        return numerator * 31 + denominator;
    }
}
