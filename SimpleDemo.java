import java.util.Scanner;


class MyNegativeException extends Exception {
    MyNegativeException(String msg) {
        super(msg);
    }
}

public class SimpleDemo {

    void ProcessInput() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if (num < 0) {

                throw new MyNegativeException("number should be positive");
            } else {

                System.out.println("Double value: " + (num * 2));
            }

        } catch (MyNegativeException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred:  NegativeNumberException: " + e.getMessage());
        }

        sc.close();
    }

    public static void main(String[] args) {
        SimpleDemo obj = new SimpleDemo();
        obj.ProcessInput();
    }
}