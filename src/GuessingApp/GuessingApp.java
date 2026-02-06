package GuessingApp;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.Random;

/**
 * Use Case 4:Error Handling and Validation 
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
 * Use Case 4: Error Handling and validation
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
 * Use Case 4: Error Handling & Validation
 *
 * Responsibilities:
 * - Initialize game configuration
 * - Accept user input
 * - Validate input using ValidationService
 * - Handle game flow without crashing on invalid input
 *
 * @author Bharati
 * @version 4.0
 */
public class GuessingApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GameConfig config = new GameConfig();

        int attempts = 0;
        int hintsUsed = 0;

        System.out.println("Guess the number between 1 and 100");

        while (attempts < config.getMaxAttempts()) {

            System.out.print("Enter your guess: ");

            try {
                /*
                 * User input is validated before
                 * being used in the game logic.
                 */
                int guess =
                        ValidationService.validateInput(
                                scanner.nextLine()
                        );

                attempts++;

                String result =
                        GuessValidator.validateGuess(
                                guess,
                                config.getTargetNumber()
                        );

                /*
                 * A hint is generated only after
                 * an incorrect guess and within
                 * the allowed hint limit.
                 */
                if (!"CORRECT".equals(result)
                        && hintsUsed < config.getMaxHints()) {

                    hintsUsed++;
                    System.out.println(
                            HintService.generateHint(
                                    config.getTargetNumber(),
                                    hintsUsed
                            )
                    );
                }

                System.out.println(result);

                /*
                 * Stop the loop immediately
                 * if the correct number is guessed.
                 */
                if ("CORRECT".equals(result)) {
                    break;
                }

            } catch (InvalidInputException e) {

                // User-friendly message
                System.out.println(e.getMessage());

                // Log invalid attempt
                InvalidAttemptLogger.log(e.getMessage());
            }
        }

        System.out.println(
                "Game Over! The number was: "
                        + config.getTargetNumber()
        );
        scanner.close();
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

class InvalidAttemptLogger {

    public static void log(String message) {
        System.err.println(
                "[INVALID INPUT] " +
                LocalDateTime.now() +
                " - " + message
        );
    }
}

/**
 * Custom exception used when
 * user input fails validation.
 *
 * This allows the game to
 * fail gracefully with a
 * meaningful message.
 */
class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
/**
 * 
 * Handles validation of user input
 * before it is used in game logic.
 *
 * All input checks are centralized
 * to keep main() clean and focused.
 */
class ValidationService {

    /**
     * Validates raw user input.
     *
     * Flow:
     * - Convert input to integer
     * - Check allowed range
     * - Throw custom exception if invalid
     */
    public static int validateInput(String input)
            throws InvalidInputException {

        try {
            int value = Integer.parseInt(input);

            if (value < 1 || value > 100) {
                throw new InvalidInputException(
                        "Number must be between 1 and 100"
                );
            }

            return value;

        } catch (NumberFormatException e) {
            throw new InvalidInputException(
                    "Invalid input. Please enter numbers only."
            );
        }
    }
}
