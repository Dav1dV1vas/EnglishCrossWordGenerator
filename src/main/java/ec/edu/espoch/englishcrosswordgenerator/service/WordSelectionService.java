package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class WordSelectionService {

    private final ArrayList<String> ignoredWords;

    public WordSelectionService() {
        this.ignoredWords = new ArrayList<>();
        loadIgnoredWords();
    }

    private void loadIgnoredWords() {
        ignoredWords.add("THE");
        ignoredWords.add("AND");
        ignoredWords.add("FOR");
        ignoredWords.add("ARE");
        ignoredWords.add("BUT");
        ignoredWords.add("YOU");
        ignoredWords.add("YOUR");
        ignoredWords.add("WITH");
        ignoredWords.add("THAT");
        ignoredWords.add("THIS");
        ignoredWords.add("FROM");
        ignoredWords.add("WERE");
        ignoredWords.add("WAS");
        ignoredWords.add("HAVE");
        ignoredWords.add("HAS");
        ignoredWords.add("HAD");
        ignoredWords.add("NOT");
        ignoredWords.add("CAN");
        ignoredWords.add("COULD");
        ignoredWords.add("WOULD");
        ignoredWords.add("SHOULD");
        ignoredWords.add("ABOUT");
        ignoredWords.add("INTO");
        ignoredWords.add("THERE");
        ignoredWords.add("THEIR");
    }

    public ArrayList<WordItem> extractSuggestedWords(Story story) {
        ArrayList<WordItem> suggestedWords = new ArrayList<>();

        if (story == null || ValidationUtil.isEmpty(story.getContent())) {
            return suggestedWords;
        }

        String[] rawWords = story.getContent().split("\\s+");
        Set<String> uniqueWords = new LinkedHashSet<>();

        for (String rawWord : rawWords) {
            String cleanWord = cleanWord(rawWord);

            if (ValidationUtil.isValidWord(cleanWord) && !ignoredWords.contains(cleanWord)) {
                uniqueWords.add(cleanWord);
            }
        }

        int id = 1;

        for (String word : uniqueWords) {
            suggestedWords.add(new WordItem(id++, word, ""));
        }

        return suggestedWords;
    }

    public void selectWord(Story story, WordItem word) {
        if (story != null && word != null) {
            word.setSelected(true);
            story.addWord(word);
        }
    }

    public void removeSelectedWord(Story story, WordItem word) {
        if (story != null && word != null) {
            word.setSelected(false);
            story.removeWord(word);
        }
    }

    public String cleanWord(String word) {
        return ValidationUtil.cleanWord(word);
    }
}