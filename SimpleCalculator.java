import java.util.Scanner;

/**
 * Simple Calculator in Java
 * Supports: Addition, Subtraction, Multiplication, Division
 */
public class SimpleCalculator {

    // Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Division
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed!");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalc = true;

        System.out.println("=============================");
        System.out.println("      Simple Calculator      ");
        System.out.println("=============================");

        while (continueCalc) {
            System.out.println("\nSelect an operation:");
            System.out.println("  1. Addition       (+)");
            System.out.println("  2. Subtraction    (-)");
            System.out.println("  3. Multiplication (*)");
            System.out.println("  4. Division       (/)");
            System.out.println("  5. Exit");
            System.out.print("\nEnter your choice (1-5): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                continue;
            }

            if (choice == 5) {
                System.out.println("\nThank you for using Simple Calculator. Goodbye!");
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice! Please select between 1 and 5.");
                continue;
            }

            double num1, num2;

            try {
                System.out.print("Enter first number:  ");
                num1 = Double.parseDouble(scanner.nextLine().trim());

                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number input! Please enter valid numeric values.");
                continue;
            }

            double result;
            String operation;

            try {
                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        operation = "+";
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        operation = "-";
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        operation = "*";
                        break;
                    case 4:
                        result = divide(num1, num2);
                        operation = "/";
                        break;
                    default:
                        System.out.println("Unexpected error occurred.");
                        continue;
                }

                // Format result: show as integer if no decimal part
                if (result == (long) result) {
                    System.out.printf("%n Result: %.1f %s %.1f = %d%n", num1, operation, num2, (long) result);
                } else {
                    System.out.printf("%n Result: %.1f %s %.1f = %.4f%n", num1, operation, num2, result);
                }

            } catch (ArithmeticException e) {
                System.out.println("\n " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String again = scanner.nextLine().trim().toLowerCase();
            if (!again.equals("yes") && !again.equals("y")) {
                System.out.println("\nThank you for using Simple Calculator. Goodbye!");
                continueCalc = false;
            }
        }

        scanner.close();
    }
}
