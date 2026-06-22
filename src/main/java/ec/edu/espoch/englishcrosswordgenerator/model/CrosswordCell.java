package ec.edu.espoch.englishcrosswordgenerator.model;

public class CrosswordCell {

    private char letter;
    private char userLetter;
    private boolean blocked;
    private boolean editable;
    private int number;

    public CrosswordCell() {
        this.letter = ' ';
        this.userLetter = ' ';
        this.blocked = true;
        this.editable = false;
        this.number = 0;
    }

    public CrosswordCell(char letter, boolean blocked, boolean editable) {
        this.letter = Character.toUpperCase(letter);
        this.userLetter = ' ';
        this.blocked = blocked;
        this.editable = editable;
        this.number = 0;
    }

    public char getLetter() {
        return letter;
    }

    public void setLetter(char letter) {
        this.letter = Character.toUpperCase(letter);
    }

    public char getUserLetter() {
        return userLetter;
    }

    public void setUserLetter(char userLetter) {
        this.userLetter = Character.toUpperCase(userLetter);
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public boolean isEditable() {
        return editable;
    }

    public void setEditable(boolean editable) {
        this.editable = editable;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}