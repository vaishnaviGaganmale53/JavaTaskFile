import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Temperature Converter ---");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            // Validate menu choice
            if (!sc.hasNextInt()) {
                System.out.println(" Please enter a valid number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            if (choice == 3) {
                System.out.println("Exiting Temperature Converter...");
                break;
            }

            if (choice != 1 && choice != 2) {
                System.out.println(" Invalid choice. Try again.");
                continue;
            }

            System.out.print("Enter temperature value: ");

            // Validate temperature input
            if (!sc.hasNextDouble()) {
                System.out.println(" Invalid temperature input.");
                sc.next();
                continue;
            }

            double temp = sc.nextDouble();
            double result;

            if (choice == 1) {
                result = (temp * 9 / 5) + 32;
                System.out.println("Temperature in Fahrenheit: " + result);
            } else {
                result = (temp - 32) * 5 / 9;
                System.out.println("Temperature in Celsius: " + result);
            }
        }

        sc.close();
    }
}
