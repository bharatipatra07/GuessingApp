package GuessingApp;

import java.util.Scanner;
import java.util.Random;

/**
 * Use Case 3:Hint Generation 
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
 * Use Case 3: Hint Generation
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


public class GuessingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random random = new Random();
        int target = random.nextInt(100) + 1;
        int attempts = 7;
        int hintCount = 0;

        System.out.println("Welcome to the Guessing App");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + attempts + " attempts.");
        System.out.println("Hints will be provided after wrong guesses.\n");

        while (attempts > 0) {

            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();

            if (guess == target) {
                System.out.println("CORRECT");
                break;
            }

            attempts--;
            hintCount++;

            if (guess > target) {
                System.out.println("HIGH");
            } else {
                System.out.println("LOW");
            }

            // Generate hint only for first 3 wrong attempts
            if (hintCount <= 3) {
                System.out.println(
                        HintService.generateHint(target, hintCount)
                );
            }

            if (attempts == 0) {
                System.out.println("Game Over!");
            }
        }

        sc.close();
    }
}

class HintService {

    /*
     * Generates hints based on number of wrong attempts.
     * Hints become more specific gradually.
     */
    public static String generateHint(int target, int hintCount) {

        if (hintCount == 1) {
            // Hint 1: Even or Odd
            return (target % 2 == 0)
                    ? "Hint: Number is EVEN"
                    : "Hint: Number is ODD";

        } else if (hintCount == 2) {
            // Hint 2: Range hint
            return (target > 50)
                    ? "Hint: Number is greater than 50"
                    : "Hint: Number is 50 or less";

        } else if (hintCount == 3) {
            // Hint 3: Divisibility hint
            if (target % 5 == 0) {
                return "Hint: Number is divisible by 5";
            } else {
                return "Hint: Number is NOT divisible by 5";
            }
        }

        return "No more hints available";
    }
}