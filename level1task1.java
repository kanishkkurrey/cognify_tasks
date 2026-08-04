package Cognify;
import java.util.Random;
import java.util.Scanner;

public class level1task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Define game settings
        int randomNumber = random.nextInt(100) + 1; // Generates a random number between 1 and 100
        int attemptsLeft = 5;
        boolean hasWon = false;

        System.out.println("=================================");
        System.out.println("  WELCOME TO THE GUESSING GAME!  ");
        System.out.println("=================================");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("You have " + attemptsLeft + " attempts to guess it right!\n");

        // 2. Game loop
        while (attemptsLeft > 0) {
            System.out.print("Enter your guess: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a valid number.\n");
                scanner.next(); 
                continue;
            }

            int userGuess = scanner.nextInt();

            // 3. Conditional statements to manage game logic
            if (userGuess == randomNumber) {
                hasWon = true;
                break;
            } else if (userGuess < randomNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }

            attemptsLeft--;
            if (attemptsLeft > 0) {
                System.out.println("Attempts remaining: " + attemptsLeft + "\n");
            }
        }

        // 4. Game outcome using conditional statements
        System.out.println("\n---------------------------------");
        if (hasWon) {
            System.out.println(" Congratulations! You guessed the correct number: " + randomNumber);
        } else {
            System.out.println(" Game Over! You ran out of attempts.");
            System.out.println("The correct number was: " + randomNumber);
        }
        System.out.println("---------------------------------");

        scanner.close();
    }
}