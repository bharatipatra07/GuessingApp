package GuessingApp;

import java.util.Random;
import java.util.Scanner;

/**
 * Use Case 2: User Guess Submission
 *
 * Responsibilities:
 * - Define game boundaries
 * - Generate random target number
 * - Store attempts and hints configuration
 * - Display game rules
 *
 * Demonstrates:
 * - Encapsulation
 * - Constructor initialization
 * - Constants (final)
 * - Random number generation
 */
class GameConfig {

    // Constants (game rules)
    private final int MIN = 1;
    private final int MAX = 100;
    private final int MAX_ATTEMPTS = 7;
    private final int MAX_HINTS = 3;

    // Encapsulated game data
    private int targetNumber;

    /**
     * Constructor
     * Automatically initializes the random target number
     */
    public GameConfig() {
        Random random = new Random();
        this.targetNumber = random.nextInt(MAX - MIN + 1) + MIN;
    }

    // Getters (controlled access)
    public int getTargetNumber() {
        return targetNumber;
    }

    public int getMaxAttempts() {
        return MAX_ATTEMPTS;
    }

    public int getMaxHints() {
        return MAX_HINTS;
    }

    /**
     * Displays game rules
     */
    public void showRules() {
        System.out.println(" Guess a number between " + MIN + " and " + MAX);
        System.out.println(" You have " + MAX_ATTEMPTS + " attempts.");
        System.out.println(" You can use up to " + MAX_HINTS + " hints.");
        System.out.println(" Hints will be given after wrong guesses.\n");
    }
}

/**
 * Use Case 2: User Guess Submission
 *
 * Responsible for:
 * - Comparing user guess with target number
 *
 * Does NOT handle input or output.
 */
class GuessValidator {

    /**
     * Compares guess with target and returns result.
     *
     * @param guess  user entered number
     * @param target generated target number
     * @return comparison result
     */
    public static String validateGuess(int guess, int target) {

        if (guess == target) {
            return "CORRECT";
        } else if (guess < target) {
            return "LOW";
        } else {
            return "HIGH";
        }
    }
}


/**
 * MAIN CLASS
 *
 * Coordinates the game flow:
 * 1. Initialize game
 * 2. Accept user guesses
 * 3. Validate guesses
 * 4. Stop when game ends
 * @author Bharati
 * @version 2.0
 */
public class GuessingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to the Guessing App");

        GameConfig config = new GameConfig();
        config.showRules();

        Scanner scanner = new Scanner(System.in);
        int attempts = 0;

        /*
         * Game loop runs until the player
         * exhausts the maximum attempts.
         */
        while (attempts < config.getMaxAttempts()) {

            System.out.print("Enter your guess: ");

            int guess = scanner.nextInt();
            attempts++;

            String result = GuessValidator.validateGuess(
                    guess,
                    config.getTargetNumber()
            );

            System.out.println(result);

            /*
             * Stop the loop immediately
             * if the correct number is guessed.
             */
            if ("CORRECT".equals(result)) {
                break;
            }
        }

        scanner.close();
    }
}