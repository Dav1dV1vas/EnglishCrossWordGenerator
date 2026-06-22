package ec.edu.espoch.englishcrosswordgenerator.structures;

import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordBoard;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordCell;

public final class BoardMatrixHelper {

    private BoardMatrixHelper() {
    }
    

    public static boolean isInside(CrosswordBoard board, int row, int column) {
        if (board == null) {
            return false;
        }

        return row >= 0
                && row < board.getRows()
                && column >= 0
                && column < board.getColumns();
    }

    public static boolean isCellEmpty(CrosswordCell cell) {
        if (cell == null) {
            return false;
        }

        return cell.isBlocked() || cell.getLetter() == ' ';
    }

    public static boolean canWriteLetter(CrosswordCell cell, char letter) {
        if (cell == null) {
            return false;
        }

        char upperLetter = Character.toUpperCase(letter);

        return cell.isBlocked()
                || cell.getLetter() == ' '
                || cell.getLetter() == upperLetter;
    }

    public static boolean isValidPosition(CrosswordBoard board, int row, int column) {
        return isInside(board, row, column);
    }

    public static void resetMatrix(CrosswordBoard board) {
        if (board != null) {
            board.clearBoard();
        }
    }
}