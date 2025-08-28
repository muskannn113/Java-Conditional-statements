import java.util.Scanner;

public class ModernCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking inputs
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Menu
        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter choice (1-4): ");
        int choice = sc.nextInt();

        // New Switch Expression (Java 14+)
        String result = switch (choice) {
            case 1 -> "Result: " + (num1 + num2);
            case 2 -> "Result: " + (num1 - num2);
            case 3 -> "Result: " + (num1 * num2);
            case 4 -> {
                if (num2 == 0) {
                    yield "Error! Division by zero not allowed.";
                } else {
                    yield "Result: " + (num1 / num2);
                }
            }
            default -> "Invalid choice! Please select between 1 and 4.";
        };

        System.out.println(result);

        sc.close();
    }
}

