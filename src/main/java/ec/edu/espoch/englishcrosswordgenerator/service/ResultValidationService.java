package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordBoard;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordCell;

public class ResultValidationService {

    private int correctAnswers;
    private int incorrectAnswers;

    public ResultValidationService() {
        this.correctAnswers = 0;
        this.incorrectAnswers = 0;
    }

    public boolean validateAnswer(String word, String answer) {
        if (word == null || answer == null) {
            return false;
        }

        return word.trim().equalsIgnoreCase(answer.trim());
    }

    public double validateBoard(Crossword crossword) {
        correctAnswers = 0;
        incorrectAnswers = 0;

        if (crossword == null || crossword.getBoard() == null) {
            return 0;
        }

        CrosswordBoard board = crossword.getBoard();

        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                CrosswordCell cell = board.getCell(row, column);

                if (cell != null && !cell.isBlocked()) {
                    if (Character.toUpperCase(cell.getLetter()) == Character.toUpperCase(cell.getUserLetter())) {
                        correctAnswers++;
                    } else {
                        incorrectAnswers++;
                    }
                }
            }
        }

        int total = correctAnswers + incorrectAnswers;

        if (total == 0) {
            return 0;
        }

        return (correctAnswers * 100.0) / total;
    }

    public String getFeedback(double score) {
        if (score >= 90) {
            return "Excellent work! Your English vocabulary is very strong.";
        }

        if (score >= 70) {
            return "Good job! You understood most of the words.";
        }

        if (score >= 50) {
            return "Nice try! Review the clues and practice again.";
        }

        return "Keep practicing. Read the story again and try once more.";
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
}