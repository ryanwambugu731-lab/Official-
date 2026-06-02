package Ryan;
import java.util.Scanner;

public class Calculator {

    // ===== Methods =====
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subt(double a, double b) {
        return a - b;
    }

    public static double mult(double a, double b) {
        return a * b;
    }

    public static double div(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return 0;
        }
        return a / b;
    }

    // Menu method now RETURNS the choice
    public static int option(Scanner input) {
    
        System.out.println("-------!Welcome to this prototype calculator!---------");
        System.out.println("Please choose an option");
        System.out.println("0. Exit the program");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        return input.nextInt();
    }

    // ===== Main =====
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    int choice;

    do {
        choice = option(input);

        switch (choice) {

            case 0 -> System.out.println("Thank you for using the app");

            case 1 -> {
                System.out.println("Enter first number:");
                double a = input.nextDouble();

                System.out.println("Enter second number:");
                double b = input.nextDouble();

                System.out.println("Result: " + add(a, b));
            }

            case 2 -> {
                System.out.println("Enter first number:");
                double a = input.nextDouble();

                System.out.println("Enter second number:");
                double b = input.nextDouble();

                System.out.println("Result: " + subt(a, b));
            }

            case 3 -> {
                System.out.println("Enter first number:");
                double a = input.nextDouble();

                System.out.println("Enter second number:");
                double b = input.nextDouble();

                System.out.println("Result: " + mult(a, b));
            }

            case 4 -> {
                System.out.println("Enter first number:");
                double a = input.nextDouble();

                System.out.println("Enter second number:");
                double b = input.nextDouble();

                System.out.println("Result: " + div(a, b));
            }

            default -> System.out.println("Invalid option.");
      }

    } while (choice != 0);

    input.close();
  }
}