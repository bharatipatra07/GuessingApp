package GuessingApp;
import java.util.Random;

/**
 * Use Case 1: Game Initialization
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
        System.out.println("Guess a number between " + MIN + " and " + MAX);
        System.out.println("You have " + MAX_ATTEMPTS + " attempts.");
        System.out.println("You can use up to " + MAX_HINTS + " hints.");
        System.out.println("Hints will be given after wrong guesses.\n");
    }
}
/**
 * GuessingApp - Use Case 1: Game Initialization
 *
 * Entry point of the application.
 * Initializes game configuration and displays rules.
 *
 * No gameplay logic implemented in this use case.
 */
public class GuessingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to the Number Guessing App!\n");

        // Initialize game configuration
        GameConfig gameConfig = new GameConfig();

        // Display game rules
        gameConfig.showRules();

        // (For testing only – remove later)
        // System.out.println("DEBUG Target Number: " + gameConfig.getTargetNumber());
    }
}