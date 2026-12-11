import java.util.ArrayList;
import java.util.List;

/**
 * Holds the state of one round of Hangman:
 * the secret word, the letters guessed so far, and how many mistakes are left.
 */
public class HangmanGame {
    public static final int MAX_WRONG_GUESSES = 6;

    private final String secretWord;
    private final List<Character> guessedLetters = new ArrayList<>();
    private int wrongGuesses = 0;

    public HangmanGame(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
    }

    /** The possible results of a guess. */
    public enum GuessResult { CORRECT, WRONG, ALREADY_GUESSED }

    public GuessResult guess(char letter) {
        letter = Character.toLowerCase(letter);

        if (guessedLetters.contains(letter)) {
            return GuessResult.ALREADY_GUESSED;
        }
        guessedLetters.add(letter);

        if (secretWord.indexOf(letter) >= 0) {
            return GuessResult.CORRECT;
        }
        wrongGuesses++;
        return GuessResult.WRONG;
    }

    /** Shows the word with unguessed letters hidden, e.g. "j _ v _". */
    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder();
        for (char c : secretWord.toCharArray()) {
            sb.append(guessedLetters.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }

    public boolean isWon() {
        for (char c : secretWord.toCharArray()) {
            if (!guessedLetters.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean isLost() {
        return wrongGuesses >= MAX_WRONG_GUESSES;
    }

    public boolean isOver() {
        return isWon() || isLost();
    }

    public int getWrongGuesses() {
        return wrongGuesses;
    }

    public int getGuessesLeft() {
        return MAX_WRONG_GUESSES - wrongGuesses;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public List<Character> getGuessedLetters() {
        return guessedLetters;
    }
}
