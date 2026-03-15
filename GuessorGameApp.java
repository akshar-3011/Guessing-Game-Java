import java.util.Scanner; // Import Scanner class to read user input from console

/**
 * GuessorGameApp
 * 
 * <p>This is the main class that starts and controls the Number Guessing Game.
 * One guessor chooses a secret number and multiple players try to guess it.</p>
 * 
 * @author Akshar
 * @version 1.1
 * @since 2025-03
 */
public class GuessorGameApp {

    /**
     * The entry point of the application.
     * Creates an Umpire object and starts the game flow.
     * 
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        
        // Create a single Scanner object to be shared across the game
        Scanner scanner = new Scanner(System.in);
        
        // Create umpire - the game controller
        Umpire umpire = new Umpire(scanner);
        
        System.out.println("=====================================");
        System.out.println("   WELCOME TO THE GUESSING GAME!    ");
        System.out.println("=====================================\n");

        /* Game loop - allows playing multiple rounds
         * Continues until the user decides to quit
         */
        do {
            umpire.playOneRound();
            
            // Ask if user wants to play again
            System.out.print("\nWould you like to play again? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            
            if (!response.startsWith("y")) {
                break;
            }
            System.out.println("\n----------------------------------------\n");
            
        } while (true);

        System.out.println("\nThank you for playing! Goodbye.");
        
        scanner.close(); // Good practice: close scanner when done
    }
}

/**
 * Represents the person who chooses the secret number.
 * The guessor picks a number that others will try to guess.
 */
class Guessor {
    
    /**
     * Asks the guessor to input a number in the valid range.
     * 
     * @param scan the Scanner object used to read input
     * @return the number chosen by the guessor (guaranteed 1–100)
     */
    int guessNumber(Scanner scan) {
        int number;
        
        // Keep asking until valid input is received
        do {
            System.out.print("Guessor, please choose a number (1-100): ");
            
            while (!scan.hasNextInt()) {
                System.out.print("That's not a number! Please enter a number (1-100): ");
                scan.next(); // discard invalid input
            }
            
            number = scan.nextInt();
            
            if (number < 1 || number > 100) {
                System.out.println("Number must be between 1 and 100. Try again.");
            }
            
        } while (number < 1 || number > 100);
        
        return number;
    }
}

/**
 * Represents a player who tries to guess the secret number.
 */
class Player {
    
    /**
     * Lets one player make their guess.
     * 
     * @param playerId the player's number (1, 2, 3, ...)
     * @param scan Scanner for reading input
     * @return the number guessed by this player
     */
    int guessNumber(int playerId, Scanner scan) {
        int guess;
        
        do {
            System.out.printf("Player %d, enter your guess (1-100): ", playerId);
            
            while (!scan.hasNextInt()) {
                System.out.print("Invalid input! Please enter a number: ");
                scan.next();
            }
            
            guess = scan.nextInt();
            
            if (guess < 1 || guess > 100) {
                System.out.println("Please guess a number between 1 and 100.");
            }
            
        } while (guess < 1 || guess > 100);
        
        return guess;
    }
}

/**
 * Manages the entire game logic:
 * <ul>
 *   <li>Collects number from guessor</li>
 *   <li>Collects guesses from all players</li>
 *   <li>Compares guesses and declares winner(s)</li>
 * </ul>
 */
class Umpire {
    
    private final Scanner scanner;
    private int secretNumberFromGuessor;
    private final int[] playersGuesses;
    private final int numberOfPlayers;
    
    /**
     * Creates a new game umpire with specified number of players.
     * 
     * @param scan shared Scanner instance
     */
    Umpire(Scanner scan) {
        this.scanner = scan;
        this.numberOfPlayers = 3;              // ← you can change this value
        this.playersGuesses = new int[numberOfPlayers];
    }
    
    /** Collects the secret number from the guessor */
    private void collectNumberFromGuessor() {
        Guessor guessor = new Guessor();
        secretNumberFromGuessor = guessor.guessNumber(scanner);
        System.out.println("\nGuessor has chosen... Players, start guessing!\n");
    }
    
    /** Collects guesses from all participating players */
    private void collectGuessesFromPlayers() {
        Player player = new Player();
        
        for (int i = 0; i < numberOfPlayers; i++) {
            playersGuesses[i] = player.guessNumber(i + 1, scanner);
        }
    }
    
    /** Compares all guesses with the secret number and shows results */
    private void compareAndAnnounceResult() {
        boolean hasWinner = false;
        
        System.out.println("\n================ RESULT ================");
        System.out.println("The secret number was: " + secretNumberFromGuessor);
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.printf("Player %d guessed → %3d", (i + 1), playersGuesses[i]);
            
            if (playersGuesses[i] == secretNumberFromGuessor) {
                System.out.println("  ★ WINNER ★");
                hasWinner = true;
            } else {
                System.out.println();
            }
        }
        
        if (!hasWinner) {
            System.out.println("\nNo one guessed correctly this time!");
        }
        
        System.out.println("========================================");
    }
    
    /**
     * Runs one complete round of the game:
     * collect → guess → compare → announce
     */
    void playOneRound() {
        collectNumberFromGuessor();
        collectGuessesFromPlayers();
        compareAndAnnounceResult();
    }
}