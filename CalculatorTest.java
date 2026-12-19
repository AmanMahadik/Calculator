public class CalculatorTest {

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Test Addition
        assert calc.add(5, 3) == 8.0 : "Addition failed";

        // Test Subtraction
        assert calc.subtract(10, 4) == 6.0 : "Subtraction failed";

        // Test Multiplication
        assert calc.multiply(3, 7) == 21.0 : "Multiplication failed";

        // Test Division
        assert calc.divide(20, 4) == 5.0 : "Division failed";

        // Test Modulus
        assert calc.modulus(10, 3) == 1.0 : "Modulus failed";

        // Test Power
        assert calc.power(2, 3) == 8.0 : "Power failed";

        // Test Division by Zero Exception
        boolean exceptionThrown = false;
        try {
            calc.divide(10, 0);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }
        assert exceptionThrown : "Division by zero did not throw exception";

        System.out.println("All Calculator tests passed successfully!");
    }
}
