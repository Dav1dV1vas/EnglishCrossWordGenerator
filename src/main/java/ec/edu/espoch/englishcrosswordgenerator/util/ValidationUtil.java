package ec.edu.espoch.englishcrosswordgenerator.util;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean areFieldsFilled(String... values) {
        if (values == null || values.length == 0) {
            return false;
        }

        for (String value : values) {
            if (isEmpty(value)) {
                return false;
            }
        }

        return true;
    }

    public static boolean isValidUsername(String username) {
        return !isEmpty(username);
    }

    public static boolean isValidPassword(String password) {
        return !isEmpty(password);
    }

    public static boolean isValidStory(String title, String content) {
        return areFieldsFilled(title, content);
    }

    public static boolean isValidWord(String word) {
        if (isEmpty(word)) {
            return false;
        }

        String cleanWord = word.trim();

        if (cleanWord.length() < AppConstants.MIN_WORD_LENGTH) {
            return false;
        }

        if (cleanWord.length() > AppConstants.MAX_WORD_LENGTH) {
            return false;
        }

        return cleanWord.matches("[a-zA-Z]+");
    }

    public static boolean isValidClue(String clue) {
        return !isEmpty(clue) && clue.trim().length() >= 5;
    }

    public static String cleanText(String text) {
        if (text == null) {
            return "";
        }

        return text.trim();
    }

    public static String cleanWord(String word) {
        if (word == null) {
            return "";
        }

        return word.trim().replaceAll("[^a-zA-Z]", "").toUpperCase();
    }
}