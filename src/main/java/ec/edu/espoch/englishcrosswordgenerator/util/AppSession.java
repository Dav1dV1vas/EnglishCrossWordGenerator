package ec.edu.espoch.englishcrosswordgenerator.util;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import java.util.ArrayList;

public final class AppSession {

    private static Story currentStory;
    private static Crossword currentCrossword;
    private static final ArrayList<WordItem> selectedWords = new ArrayList<>();

    private AppSession() {
    }

    public static Story getCurrentStory() {
        return currentStory;
    }

    public static void setCurrentStory(Story story) {
        currentStory = story;
    }

    public static Crossword getCurrentCrossword() {
        return currentCrossword;
    }

    public static void setCurrentCrossword(Crossword crossword) {
        currentCrossword = crossword;
    }

    public static ArrayList<WordItem> getSelectedWords() {
        return selectedWords;
    }

    public static void setSelectedWords(ArrayList<WordItem> words) {
        ArrayList<WordItem> copyWords = new ArrayList<>();

        if (words != null) {
            copyWords.addAll(words);
        }

        selectedWords.clear();
        selectedWords.addAll(copyWords);
    }

    public static void clearSession() {
        currentStory = null;
        currentCrossword = null;
        selectedWords.clear();
    }
}