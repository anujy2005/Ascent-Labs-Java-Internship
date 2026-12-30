package Task1;

import java.util.Random;
import java.util.Scanner;

/**
 * Task 1 - Number Guessing Game
 * The computer picks a secret number from 1 to 100.
 * The player keeps guessing until the number is found.
 */
public class NumberGuessingGame {

    static final int MIN = 1;
    static final int MAX = 100;

    public static void main(String[] args) {
        int secret = chooseSecretNumber(args);
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean guessedCorrectly = false;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("I have picked a number between " + MIN + " and " + MAX + ".");
        System.out.println("Can you guess it?");

        while (!guessedCorrectly) {
            System.out.print("Enter your guess (" + MIN + "-" + MAX + "): ");

            // If input ends (for example Ctrl+Z in PowerShell), stop safely.
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("Input ended. Game stopped.");
                return;
            }

            String line = scanner.nextLine().trim();
            int guess;

            // Validation 1: must be a whole number
            try {
                guess = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please type a whole number like 42.");
                continue; // does NOT count as an attempt
            }

            // Validation 2: must be inside the range
            if (guess < MIN || guess > MAX) {
                System.out.println("Out of range! Please guess between " + MIN + " and " + MAX + ".");
                continue; // does NOT count as an attempt
            }

            attempts++; // only valid guesses are counted

            if (guess > secret) {
                System.out.println("Too High!");
            } else if (guess < secret) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Correct!");
                guessedCorrectly = true;
            }
        }

        if (attempts == 1) {
            System.out.println("You guessed it in 1 attempt. Amazing!");
        } else {
            System.out.println("You guessed it in " + attempts + " attempts.");
        }
    }

    /**
     * Normally returns a random number 1..100.
     * For TESTING only: if you pass a number as a command-line argument
     * (example: java NumberGuessingGame 42) that number is used as the secret.
     */
    static int chooseSecretNumber(String[] args) {
        if (args.length > 0) {
            try {
                int fixed = Integer.parseInt(args[0].trim());
                if (fixed >= MIN && fixed <= MAX) {
                    System.out.println("[TEST MODE] Secret number is fixed.");
                    return fixed;
                }
            } catch (NumberFormatException e) {
                // fall through to the warning below
            }
            System.out.println("Warning: argument must be a number from " + MIN + " to " + MAX
                    + ". Using a random number instead.");
        }
        Random random = new Random();
        return random.nextInt(MAX - MIN + 1) + MIN; // nextInt(100) gives 0..99, so +1
    }
}
