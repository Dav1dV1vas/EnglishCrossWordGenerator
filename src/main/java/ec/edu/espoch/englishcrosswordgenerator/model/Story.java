package ec.edu.espoch.englishcrosswordgenerator.model;

import java.util.ArrayList;

public class Story extends BaseEntity {

    private String title;
    private String content;
    private Difficulty level;
    private ArrayList<WordItem> selectedWords;

    public Story() {
        super();
        this.selectedWords = new ArrayList<>();
        this.level = Difficulty.EASY;
    }

    public Story(int id, String title, String content, Difficulty level) {
        super(id);
        this.title = title;
        this.content = content;
        this.level = level;
        this.selectedWords = new ArrayList<>();
    }

    public void addWord(WordItem word) {
        if (word != null && !selectedWords.contains(word)) {
            selectedWords.add(word);
            updateTimestamp();
        }
    }

    public void removeWord(WordItem word) {
        if (word != null) {
            selectedWords.remove(word);
            updateTimestamp();
        }
    }

    public void clearWords() {
        selectedWords.clear();
        updateTimestamp();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        updateTimestamp();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        updateTimestamp();
    }

    public Difficulty getLevel() {
        return level;
    }

    public void setLevel(Difficulty level) {
        this.level = level;
        updateTimestamp();
    }

    public ArrayList<WordItem> getSelectedWords() {
        return selectedWords;
    }

    public void setSelectedWords(ArrayList<WordItem> selectedWords) {
        this.selectedWords = selectedWords;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return title;
    }
}