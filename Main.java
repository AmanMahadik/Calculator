import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();
        boolean keepRunning = true;

        System.out.println("=== Java Console Calculator ===");

        while (keepRunning) {
            System.out.print("\nEnter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter an operator (+, -, *, /, %, ^): ");
            char operator = scanner.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            try {
                double result;
                switch (operator) {
                    case '+': result = calc.add(num1, num2); break;
                    case '-': result = calc.subtract(num1, num2); break;
                    case '*': result = calc.multiply(num1, num2); break;
                    case '/': result = calc.divide(num1, num2); break;
                    case '%': result = calc.modulus(num1, num2); break;
                    case '^': result = calc.power(num1, num2); break;
                    default:
                        System.out.println("Error: Invalid operator.");
                        continue;
                }
                System.out.printf("Result: %.2f %c %.2f = %.2f%n", num1, operator, num2, result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (y/n): ");
            char choice = scanner.next().charAt(0);
            if (choice == 'n' || choice == 'N') {
                keepRunning = false;
                System.out.println("Calculator closed.");
            }
        }

        scanner.close();
    }
}
