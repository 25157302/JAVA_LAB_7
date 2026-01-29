import java.util.Scanner;

class Time {
    int hours;
    int minutes;
    int seconds;

    void takeTime() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter hours: ");
            hours = sc.nextInt();
            if (hours > 24 || hours < 0) {
                throw new HrsException("hour is not greater than 24");
            }

            System.out.print("Enter minutes: ");
            minutes = sc.nextInt();
            if (minutes > 60 || minutes < 0) {
                throw new MinException("minute is not greater than 60");
            }

            System.out.print("Enter seconds: ");
            seconds = sc.nextInt();
            if (seconds > 60 || seconds < 0) {
                throw new SecException("second is not greater than 60");
            }

            System.out.println("Correct Time-> " + hours + ":" + minutes + ":" + seconds);

        } catch (HrsException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: InvalidHourException:" + e.getMessage());
        } catch (MinException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: InvalidMinuteException:" + e.getMessage());
        } catch (SecException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: InvalidSecondException:" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Some other error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}