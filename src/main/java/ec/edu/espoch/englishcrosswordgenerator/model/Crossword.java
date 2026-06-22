package ec.edu.espoch.englishcrosswordgenerator.model;

import java.util.ArrayList;

public class Crossword extends BaseEntity {

    private String title;
    private CrosswordBoard board;
    private ArrayList<WordItem> words;
    private ArrayList<WordPlacement> placements;
    private Difficulty difficulty;

    public Crossword() {
        super();
        this.board = new CrosswordBoard();
        this.words = new ArrayList<>();
        this.placements = new ArrayList<>();
        this.difficulty = Difficulty.EASY;
    }

    public Crossword(int id, String title, Difficulty difficulty) {
        super(id);
        this.title = title;
        this.difficulty = difficulty;
        this.board = new CrosswordBoard();
        this.words = new ArrayList<>();
        this.placements = new ArrayList<>();
    }

    public void addWord(WordItem word) {
        if (word != null && !words.contains(word)) {
            words.add(word);
            updateTimestamp();
        }
    }

    public void addPlacement(WordPlacement placement) {
        if (placement != null) {
            placements.add(placement);
            updateTimestamp();
        }
    }

    public void clearCrossword() {
        words.clear();
        placements.clear();
        board.clearBoard();
        updateTimestamp();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        updateTimestamp();
    }

    public CrosswordBoard getBoard() {
        return board;
    }

    public void setBoard(CrosswordBoard board) {
        this.board = board;
        updateTimestamp();
    }

    public ArrayList<WordItem> getWords() {
        return words;
    }

    public void setWords(ArrayList<WordItem> words) {
        this.words = words;
        updateTimestamp();
    }

    public ArrayList<WordPlacement> getPlacements() {
        return placements;
    }

    public void setPlacements(ArrayList<WordPlacement> placements) {
        this.placements = placements;
        updateTimestamp();
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return title;
    }
}