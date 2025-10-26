package java_internship_projects;

import java.util.Random;
import java.util.Scanner;

// Custom Exception class for invalid input
class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}


// Main Number Guessing Game class
public class NumberGuessingGame {

    // getValidGuess method to get a valid integer guess from user
    public static int getValidGuess(Scanner scn, int lowerLimit, int upperLimit) throws InvalidInputException {
        if (!scn.hasNextInt()) { // Check if input is integer
            scn.next(); // Clear invalid input
            throw new InvalidInputException("Invalid Input! Please enter a valid number.");
        }

        int guess = scn.nextInt();

        // Check if guess is within the valid range
        if (guess < lowerLimit || guess > upperLimit) {
            throw new InvalidInputException("Please enter a number between " + lowerLimit + " and " + upperLimit);
        }
        return guess;
    }

    // playGame method to play one round of the game
    public static void playGame(Scanner scn, Random random) {
        int lowerLimit = 1;
        int upperLimit = 100;
        int randomNumber = random.nextInt(upperLimit - lowerLimit + 1) + lowerLimit; // Generate random number
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessCorrectly = false;

        System.out.println("User has to select a number between " + lowerLimit + " and " + upperLimit + ".");
        System.out.println("He has " + maxAttempts + " attempts to guess it correctly");

        // Loop for user attempts
        while (attempts < maxAttempts) {
            try {
                System.out.print("Enter your number: ");
                int guess = getValidGuess(scn, lowerLimit, upperLimit); // Get valid guess
                attempts++;

                if (guess == randomNumber) {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                    guessCorrectly = true;
                    break;
                } else if (guess < randomNumber) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));

            } catch (InvalidInputException e) {
                // Handle invalid input
                System.out.println("Error: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
        }

        // If user fails all attempts
        if (!guessCorrectly) {
            System.out.println("\nSorry! You have used all attempts.");
            System.out.println("The correct number was: " + randomNumber);
        }
    }

    // askToPlayAgain method to ask user if they want to play again
    public static boolean askToPlayAgain(Scanner scn) {
        while (true) {
            try {
                System.out.print("\nDo you want to play again? (yes/no): ");

                if (!scn.hasNext()) {
                    scn.next(); // Clear invalid input
                    throw new InvalidInputException("Invalid input! Please type 'yes' or 'no'.");
                }

                String choice = scn.next().trim().toLowerCase();

                // Check if input is valid
                if (!choice.equals("yes") && !choice.equals("no")) {
                    throw new InvalidInputException("Invalid input! Please type 'yes' or 'no'.");
                }

                return choice.equals("yes");

            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // waitForSeconds method to pause execution for given seconds
    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000); // Pause
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restore interrupted status
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;

        // Loop until user decides not to play
        while (playAgain) {
            try {
                playGame(scn, random); // for play
                waitForSeconds(5); // for pause
                playAgain = askToPlayAgain(scn); // Ask to play again
            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
                break;
            }
        }

        System.out.println("\nThanks for playing! Goodbye!");
        scn.close(); // Close scanner
    }
}
