import java.util.Random;

/**
 * Stores the words the game can pick from, grouped by category.
 */
public class WordBank {
    private static final String[] CATEGORIES = {"Animals", "Countries", "Programming"};

    private static final String[][] WORDS = {
        {"elephant", "giraffe", "penguin", "kangaroo", "dolphin", "squirrel", "octopus", "cheetah"},
        {"canada", "brazil", "japan", "germany", "australia", "mexico", "egypt", "norway"},
        {"variable", "function", "compiler", "keyboard", "algorithm", "database", "debugging", "java"}
    };

    private final Random random = new Random();

    public String[] getCategories() {
        return CATEGORIES;
    }

    /** Picks a random word from the chosen category (0, 1, or 2). */
    public String getRandomWord(int categoryIndex) {
        String[] list = WORDS[categoryIndex];
        return list[random.nextInt(list.length)];
    }
}
