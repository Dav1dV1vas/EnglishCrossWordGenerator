package ec.edu.espoch.englishcrosswordgenerator.model;

public class Clue extends BaseEntity {

    private String description;
    private int hintNumber;

    public Clue() {
        super();
    }

    public Clue(int id, String description, int hintNumber) {
        super(id);
        this.description = description;
        this.hintNumber = hintNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        updateTimestamp();
    }

    public int getHintNumber() {
        return hintNumber;
    }

    public void setHintNumber(int hintNumber) {
        this.hintNumber = hintNumber;
        updateTimestamp();
    }
}