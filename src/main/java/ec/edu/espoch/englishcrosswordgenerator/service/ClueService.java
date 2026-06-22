package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.model.Clue;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import java.util.HashMap;

public class ClueService {

    private final HashMap<String, String> clueMap;

    public ClueService() {
        this.clueMap = new HashMap<>();
    }

    public void addClue(String word, String clue) {
        if (ValidationUtil.isValidWord(word) && ValidationUtil.isValidClue(clue)) {
            clueMap.put(word.trim().toUpperCase(), clue.trim());
        }
    }

    public String getClue(String word) {
        if (ValidationUtil.isEmpty(word)) {
            return "";
        }

        return clueMap.getOrDefault(word.trim().toUpperCase(), "");
    }

    public void removeClue(String word) {
        if (!ValidationUtil.isEmpty(word)) {
            clueMap.remove(word.trim().toUpperCase());
        }
    }

    public HashMap<String, String> getAllClues() {
        return new HashMap<>(clueMap);
    }

    public boolean validateClues(ArrayList<WordItem> words) {
        if (words == null || words.isEmpty()) {
            return false;
        }

        for (WordItem word : words) {
            if (word == null || ValidationUtil.isEmpty(word.getWord())) {
                return false;
            }

            String clue = getClue(word.getWord());

            if (!ValidationUtil.isValidClue(clue)) {
                return false;
            }
        }

        return true;
    }

    public void applyCluesToWords(ArrayList<WordItem> words) {
        if (words == null) {
            return;
        }

        int hintNumber = 1;

        for (WordItem word : words) {
            String clueText = getClue(word.getWord());

            if (!ValidationUtil.isEmpty(clueText)) {
                Clue clue = new Clue(hintNumber, clueText, hintNumber);
                word.setClue(clue);
                hintNumber++;
            }
        }
    }

    public void clearClues() {
        clueMap.clear();
    }
}