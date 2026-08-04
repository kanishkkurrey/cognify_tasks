package Cognify;

import java.util.Scanner;

public class level2task2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueConverting = true;

        System.out.println("=================================");
        System.out.println("   TEMPERATURE CONVERTER APP    ");
        System.out.println("=================================");

        while (continueConverting) {
            // Step 1 & 3: Display conversion direction options
            System.out.println("\nSelect Conversion Direction:");
            System.out.println("1. Celsius (°C) to Fahrenheit (°F)");
            System.out.println("2. Fahrenheit (°F) to Celsius (°C)");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid choice! Please enter a valid number (1, 2, or 3).");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice == 3) {
                continueConverting = false;
                System.out.println("\nThank you for using the Temperature Converter!");
                break;
            }

            if (choice != 1 && choice != 2) {
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
                continue;
            }

            // Step 1: Accept temperature input
            System.out.print("Enter the temperature value to convert: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid temperature value! Please enter a numeric value.");
                scanner.next(); 
                continue;
            }

            double temperature = scanner.nextDouble();

            // Step 2: Perform conversion logic
            if (choice == 1) {
                double fahrenheit = celsiusToFahrenheit(temperature);
                System.out.printf("--> %.2f°C is equal to %.2f°F%n", temperature, fahrenheit);
            } else {
                double celsius = fahrenheitToCelsius(temperature);
                System.out.printf("--> %.2f°F is equal to %.2f°C%n", temperature, celsius);
            }
        }

        scanner.close();
    }

    // Formulas:
    // °F = (°C * 9/5) + 32
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // °C = (°F - 32) * 5/9
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}