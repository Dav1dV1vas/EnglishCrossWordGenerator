package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordBoard;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordCell;
import ec.edu.espoch.englishcrosswordgenerator.model.Direction;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.model.WordPlacement;
import ec.edu.espoch.englishcrosswordgenerator.structures.BoardMatrixHelper;
import ec.edu.espoch.englishcrosswordgenerator.structures.PlacementStack;
import ec.edu.espoch.englishcrosswordgenerator.structures.WordQueue;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import java.util.Comparator;

public class BasicCrosswordGenerator implements CrosswordGenerator {

    private final int defaultRows;
    private final int defaultColumns;
    private final WordQueue wordQueue;
    private final PlacementStack placementStack;

    public BasicCrosswordGenerator() {
        this.defaultRows = AppConstants.DEFAULT_BOARD_ROWS;
        this.defaultColumns = AppConstants.DEFAULT_BOARD_COLUMNS;
        this.wordQueue = new WordQueue();
        this.placementStack = new PlacementStack();
    }

    @Override
    public Crossword generate(ArrayList<WordItem> words) {
        Crossword crossword = new Crossword();
        crossword.setTitle("Generated English Crossword");

        CrosswordBoard board = new CrosswordBoard(defaultRows, defaultColumns);
        crossword.setBoard(board);

        if (words == null || words.isEmpty()) {
            return crossword;
        }

        ArrayList<WordItem> validWords = prepareWords(words);

        if (validWords.isEmpty()) {
            return crossword;
        }

        wordQueue.clear();
        placementStack.clear();

        for (WordItem word : validWords) {
            wordQueue.enqueue(word);
        }

        int clueNumber = 1;

        if (!wordQueue.isEmpty()) {
            WordItem firstWord = wordQueue.dequeue();
            WordPlacement firstPlacement = placeFirstWord(board, firstWord, clueNumber);

            if (firstPlacement != null) {
                crossword.addWord(firstWord);
                crossword.addPlacement(firstPlacement);
                placementStack.push(firstPlacement);
                clueNumber++;
            }
        }

        while (!wordQueue.isEmpty()) {
            WordItem currentWord = wordQueue.dequeue();
            WordPlacement placement = tryPlaceWord(board, currentWord, clueNumber);

            if (placement != null) {
                crossword.addWord(currentWord);
                crossword.addPlacement(placement);
                placementStack.push(placement);
                clueNumber++;
            }
        }

        return crossword;
    }

    private ArrayList<WordItem> prepareWords(ArrayList<WordItem> words) {
        ArrayList<WordItem> validWords = new ArrayList<>();

        for (WordItem wordItem : words) {
            if (wordItem != null && ValidationUtil.isValidWord(wordItem.getWord())) {
                wordItem.setWord(ValidationUtil.cleanWord(wordItem.getWord()));
                validWords.add(wordItem);
            }
        }

        validWords.sort(Comparator.comparingInt((WordItem w) -> w.getWord().length()).reversed());

        return validWords;
    }

    private WordPlacement placeFirstWord(CrosswordBoard board, WordItem wordItem, int clueNumber) {
        String word = wordItem.getWord();

        if (word.length() > board.getColumns()) {
            return null;
        }

        int row = board.getRows() / 2;
        int column = (board.getColumns() - word.length()) / 2;

        WordPlacement placement = new WordPlacement(wordItem, row, column, Direction.HORIZONTAL, clueNumber);
        board.placeWord(placement);

        return placement;
    }

    private WordPlacement tryPlaceWord(CrosswordBoard board, WordItem wordItem, int clueNumber) {
        String word = wordItem.getWord();

        WordPlacement intersectionPlacement = findPlacementByIntersection(board, wordItem, clueNumber);

        if (intersectionPlacement != null) {
            board.placeWord(intersectionPlacement);
            return intersectionPlacement;
        }

        WordPlacement freePlacement = findFreePlacement(board, wordItem, clueNumber);

        if (freePlacement != null) {
            board.placeWord(freePlacement);
            return freePlacement;
        }

        return null;
    }

    private WordPlacement findPlacementByIntersection(CrosswordBoard board, WordItem wordItem, int clueNumber) {
        String word = wordItem.getWord();

        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                CrosswordCell cell = board.getCell(row, column);

                if (cell == null || cell.isBlocked()) {
                    continue;
                }

                for (int index = 0; index < word.length(); index++) {
                    if (cell.getLetter() == word.charAt(index)) {
                        int horizontalStartColumn = column - index;
                        int verticalStartRow = row - index;

                        if (canPlaceHorizontal(board, word, row, horizontalStartColumn)) {
                            return new WordPlacement(wordItem, row, horizontalStartColumn, Direction.HORIZONTAL, clueNumber);
                        }

                        if (canPlaceVertical(board, word, verticalStartRow, column)) {
                            return new WordPlacement(wordItem, verticalStartRow, column, Direction.VERTICAL, clueNumber);
                        }
                    }
                }
            }
        }

        return null;
    }

    private WordPlacement findFreePlacement(CrosswordBoard board, WordItem wordItem, int clueNumber) {
        String word = wordItem.getWord();

        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                if (canPlaceHorizontal(board, word, row, column)) {
                    return new WordPlacement(wordItem, row, column, Direction.HORIZONTAL, clueNumber);
                }

                if (canPlaceVertical(board, word, row, column)) {
                    return new WordPlacement(wordItem, row, column, Direction.VERTICAL, clueNumber);
                }
            }
        }

        return null;
    }

    private boolean canPlaceHorizontal(CrosswordBoard board, String word, int row, int column) {
        if (!BoardMatrixHelper.isInside(board, row, column)) {
            return false;
        }

        if (column + word.length() > board.getColumns()) {
            return false;
        }

        for (int i = 0; i < word.length(); i++) {
            CrosswordCell cell = board.getCell(row, column + i);

            if (!BoardMatrixHelper.canWriteLetter(cell, word.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private boolean canPlaceVertical(CrosswordBoard board, String word, int row, int column) {
        if (!BoardMatrixHelper.isInside(board, row, column)) {
            return false;
        }

        if (row + word.length() > board.getRows()) {
            return false;
        }

        for (int i = 0; i < word.length(); i++) {
            CrosswordCell cell = board.getCell(row + i, column);

            if (!BoardMatrixHelper.canWriteLetter(cell, word.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}