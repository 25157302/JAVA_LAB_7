public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        System.out.println("=== Handling ArithmeticException ===\n");


        int numerator = 10;
        int denominator = 0;

        try {
            System.out.println("Try block: Attempting division operation...");
            System.out.println("Operation: " + numerator + " / " + denominator);


            int result = numerator / denominator;

            System.out.println("Result: " + result);
            System.out.println("Division successful!");

        } catch (ArithmeticException e) {

            System.out.println("\nCatch block: ArithmeticException caught!");
            System.out.println("Error Message: " + e.getMessage());
            System.out.println("Division by zero is mathematically undefined.");

        } finally {
            // Finally block always executes
            System.out.println("\nFinally block: This always executes!");
            System.out.println("Cleanup operations typically go here.");
        }

        System.out.println("\nProgram continues normally after try-catch-finally.");

        // Demonstrate successful division
        System.out.println("\n--- Another Example (Successful Division) ---");

        try {
            int num1 = 20;
            int num2 = 5;
            int result2 = num1 / num2;
            System.out.println("Try block: " + num1 + " / " + num2 + " = " + result2);

        } catch (ArithmeticException e) {
            System.out.println("Catch block: " + e.getMessage());

        } finally {
            System.out.println("Finally block: Executed for successful division too!");
        }
    }
}