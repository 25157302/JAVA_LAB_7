import java.util.Scanner;

public class ArrayExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create an array of size 4
        int[] numbers = new int[4];

        System.out.println("Enter 4 numbers:");

        try {
            // This loop will try to store 5 numbers in a size-4 array
            // This will cause ArrayIndexOutOfBoundsException at index 4
            for (int i = 0; i <= 4; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();
            }

            System.out.println("Numbers entered successfully!");

        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle the exception
            System.out.println("Exception in thread \"main\" java.lang.ArrayIndexOutOfBoundsException: " +
                    e.getMessage());
            System.out.println("\nExplanation: You tried to access index 4, but array size is only 4 (indices 0-3)");
        } catch (Exception e) {
            // Handle any other exceptions
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("\nScanner closed. Program execution completed.");
        }

        // Show what was successfully stored in the array
        System.out.println("\nSuccessfully stored numbers (before exception):");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
    }
}