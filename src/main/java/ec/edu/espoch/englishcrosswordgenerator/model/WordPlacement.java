package ec.edu.espoch.englishcrosswordgenerator.model;

public class WordPlacement {

    private WordItem word;
    private int row;
    private int column;
    private Direction direction;
    private int clueNumber;

    public WordPlacement() {
    }

    public WordPlacement(WordItem word, int row, int column, Direction direction, int clueNumber) {
        this.word = word;
        this.row = row;
        this.column = column;
        this.direction = direction;
        this.clueNumber = clueNumber;
    }

    public WordItem getWord() {
        return word;
    }

    public void setWord(WordItem word) {
        this.word = word;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getClueNumber() {
        return clueNumber;
    }

    public void setClueNumber(int clueNumber) {
        this.clueNumber = clueNumber;
    }
}