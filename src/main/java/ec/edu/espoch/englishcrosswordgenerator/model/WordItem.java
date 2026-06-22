package ec.edu.espoch.englishcrosswordgenerator.model;

public class WordItem extends BaseEntity {

    private String word;
    private String meaning;
    private boolean selected;
    private Clue clue;

    public WordItem() {
        super();
    }

    public WordItem(int id, String word, String meaning) {
        super(id);
        this.word = word;
        this.meaning = meaning;
        this.selected = false;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
        updateTimestamp();
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
        updateTimestamp();
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        updateTimestamp();
    }

    public Clue getClue() {
        return clue;
    }

    public void setClue(Clue clue) {
        this.clue = clue;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return word;
    }
}