import java.util.Scanner;

/**
 * Command-line Hangman.
 * Pick a category, then guess the word one letter at a time.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WordBank wordBank = new WordBank();
        int wins = 0;
        int losses = 0;

        System.out.println("=== HANGMAN ===");

        boolean playAgain = true;
        while (playAgain) {
            int category = chooseCategory(scanner, wordBank);
            if (category < 0) {
                break; // Input ended.
            }
            HangmanGame game = new HangmanGame(wordBank.getRandomWord(category));

            playRound(scanner, game);

            if (game.isWon()) {
                wins++;
                System.out.println("\nYou won! The word was: " + game.getSecretWord().toUpperCase());
            } else {
                losses++;
                System.out.println("\nOut of guesses! The word was: " + game.getSecretWord().toUpperCase());
            }
            System.out.println("Score: " + wins + " wins, " + losses + " losses");

            System.out.print("\nPlay again? (y/n): ");
            playAgain = scanner.hasNextLine() && scanner.nextLine().trim().equalsIgnoreCase("y");
        }

        System.out.println("Thanks for playing!");
    }

    private static void playRound(Scanner scanner, HangmanGame game) {
        while (!game.isOver()) {
            System.out.println();
            System.out.println(Drawing.forWrongGuesses(game.getWrongGuesses()));
            System.out.println("\nWord:    " + game.getMaskedWord());
            System.out.println("Guessed: " + game.getGuessedLetters());
            System.out.println("Guesses left: " + game.getGuessesLeft());
            System.out.print("Guess a letter: ");

            if (!scanner.hasNextLine()) {
                return; // Input ended.
            }
            String input = scanner.nextLine().trim();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Please type a single letter.");
                continue;
            }

            switch (game.guess(input.charAt(0))) {
                case CORRECT:
                    System.out.println("Yes! '" + input + "' is in the word.");
                    break;
                case WRONG:
                    System.out.println("Nope, no '" + input + "'.");
                    break;
                case ALREADY_GUESSED:
                    System.out.println("You already guessed '" + input + "'. Try another letter.");
                    break;
            }
        }
        System.out.println();
        System.out.println(Drawing.forWrongGuesses(game.getWrongGuesses()));
    }

    /** Shows the categories and returns the one picked (0-based), or -1 if input ended. */
    private static int chooseCategory(Scanner scanner, WordBank wordBank) {
        String[] categories = wordBank.getCategories();
        while (true) {
            System.out.println("\nChoose a category:");
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
            System.out.print("Your choice: ");

            if (!scanner.hasNextLine()) {
                return -1;
            }
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= categories.length) {
                    return choice - 1;
                }
            } catch (NumberFormatException e) {
                // Fall through to the message below.
            }
            System.out.println("Please enter a number from 1 to " + categories.length + ".");
        }
    }
}
