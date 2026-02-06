package GuessingApp;

import java.io.*;
import java.util.Scanner;
import java.time.LocalDateTime;

/**
 * Represents a single game result.
 * Used for object persistence.
 */
class GameResult implements Serializable {

    private final String player;
    private final int attempts;
    private final boolean win;

    public GameResult(String player, int attempts, boolean win) {
        this.player = player;
        this.attempts = attempts;
        this.win = win;
    }

    public String toFileString() {
        return "Player: " + player +
                ", Attempts: " + attempts +
                ", Result: " + (win ? "WIN" : "LOSE");
    }
}


/**
 *
 * This class is responsible for persisting
 * the final game result after the game ends.
 *
 * Results are stored in a file so that
 * game history is not lost after exit.
 */
class StorageService {
	
	private static final String BASE_PATH =
	        System.getProperty("user.dir") + "/src";

	private static final String DIR_NAME = BASE_PATH + "/data";
	private static final String FILE_NAME = DIR_NAME + "/game_results.txt";

    /**
     * Saves the final outcome of the game.
     *
     * Each record contains:
     * - Player name
     * - Number of attempts used
     * - Win or loss result
     */
    public static void saveResult(String player,
                                  int attempts,
                                  boolean win) {
    	// Ensure data directory exists
        File dir = new File(DIR_NAME);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        try (BufferedWriter writer =
                new BufferedWriter(
                        new FileWriter(FILE_NAME, true))) {

       writer.write(
               "Player: " + player +
               ", Attempts: " + attempts +
               ", Result: " + (win ? "WIN" : "LOSE")
       );
       writer.newLine();

   } catch (IOException e) {
       System.out.println("Unable to save game result.");
   }

    }

    /**
     * Retrieves and displays all past game results.
     */
    public static void displayResults() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous game records found.");
            return;
        }

        System.out.println("\nPrevious Game Results:");
        System.out.println("--------------------------------");

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Unable to read game history.");
        }
    }
}

class GameConfig {
	private final int targetNumber;
    private final int maxAttempts;
    private final int maxHints;

    public GameConfig() {
        this.targetNumber = (int) (Math.random() * 100) + 1;
        this.maxAttempts = 5;
        this.maxHints = 3;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getMaxHints() {
        return maxHints;
    }

    public void showRules() {
        System.out.println("Rules:");
        System.out.println("- Guess a number between 1 and 100");
        System.out.println("- Maximum attempts: " + maxAttempts);
        System.out.println("- Maximum hints: " + maxHints);
        System.out.println();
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


/**
 * Handles game lifecycle decisions.
 *
 * This class is responsible for deciding
 * whether the game should restart or exit
 * based on user choice.
 */
class GameController {

    /**
     * Ask player if they want to restart.
     *
     * @return true = restart, false = exit
     */
    public static boolean restartGame(Scanner scanner) {
        System.out.print("\nDo you want to play again? (yes/no): ");
        return scanner.nextLine().equalsIgnoreCase("yes");
    }
}


/**
 * MAIN CLASS
 *
 * Use Case 6: Game Restart & Exit
 *
 * This class coordinates the complete game lifecycle,
 * allowing the player to replay or exit gracefully.
 *
 * Responsibilities:
 *  - Start a new game session
 *  - Execute the guessing flow
 *  - Persist game results
 *  - Restart or exit based on user choice
 *  - Perform proper resource cleanup
 *
 * @author Bharati
 * @version 6.0
 */
public class GuessingApp {

    public static void main(String[] args)
            throws InvalidInputException {

        Scanner scanner = new Scanner(System.in);
        boolean restart;

        System.out.println("===============================");
        System.out.println("Welcome to the Guessing App");
        System.out.println("===============================\n");

        // Ask player name once
        System.out.print("Enter Player Name: ");
        String player = scanner.nextLine();

        // Show history once
        StorageService.displayResults();

        /*
         * OUTER LOOP → controls restart
         */
        do {

            GameConfig config = new GameConfig();
            config.showRules();

            int attempts = 0;
            int hintsUsed = 0;
            boolean win = false;

            /*
             * INNER LOOP → single game session
             */
            while (attempts < config.getMaxAttempts()) {

                System.out.print("Enter your guess: ");

                try {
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

                    if ("CORRECT".equals(result)) {
                        win = true;
                        System.out.println("Correct! You won!");
                        break;
                    }

                    if (hintsUsed < config.getMaxHints()) {
                        hintsUsed++;
                        System.out.println(
                                HintService.generateHint(
                                        config.getTargetNumber(),
                                        hintsUsed
                                )
                        );
                    }

                    System.out.println(result);

                } catch (InvalidInputException e) {
                    System.out.println(e.getMessage());
                }
            }

            /*
             * Persist result after each session
             */
            StorageService.saveResult(player, attempts, win);

            System.out.println("\nGame Over!");
            System.out.println("Number was: " +
                    config.getTargetNumber());

            /*
             * Ask restart
             */
            restart = GameController.restartGame(scanner);

        } while (restart);

        /*
         * Graceful shutdown
         */
        System.out.println("\nThanks for playing!");
        System.out.println("Final Game History:");
        StorageService.displayResults();

        scanner.close();
    }
}
