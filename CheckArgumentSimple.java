
import java.util.Scanner;

class CheckArgument extends Exception {
    CheckArgument() {
        super("Not enough arguments");
    }
}

public class CheckArgumentSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter 4 numbers (space separated): ");
            String input = sc.nextLine();
            String[] numbers = input.split(" ");

            if (numbers.length < 4) {
                throw new CheckArgument();
            }

            int sum = 0;
            for (int i = 0; i < 4; i++) {
                int num = Integer.parseInt(numbers[i]);
                sum = sum + (num * num);
            }

            System.out.println("Result: " + sum);

        } catch (CheckArgument e) {
            System.out.println("Exception occurred - CheckArgument");
        } catch (Exception e) {
            System.out.println("Error: Enter valid numbers");
        }

        sc.close();
    }
}