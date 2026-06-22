package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordBoard;
import ec.edu.espoch.englishcrosswordgenerator.model.CrosswordCell;
import ec.edu.espoch.englishcrosswordgenerator.model.Direction;
import ec.edu.espoch.englishcrosswordgenerator.model.WordPlacement;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class CrosswordViewController extends BaseController {

    @FXML
    private Label lblCrosswordTitle;

    @FXML
    private GridPane gridPaneBoard;

    @FXML
    private ListView<String> lstClues;

    @FXML
    @Override
    public void initialize() {
        showBoard();
        loadClues();
    }

    private void showBoard() {
        Crossword crossword = AppSession.getCurrentCrossword();

        if (crossword == null || crossword.getBoard() == null) {
            showWarning("No hay crucigrama generado.");
            return;
        }

        lblCrosswordTitle.setText(crossword.getTitle());
        gridPaneBoard.getChildren().clear();

        CrosswordBoard board = crossword.getBoard();

        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                CrosswordCell cell = board.getCell(row, column);

                if (cell == null || cell.isBlocked()) {
                    Label blockedCell = createBlockedCell();
                    gridPaneBoard.add(blockedCell, column, row);
                } else {
                    TextField editableCell = createEditableCell(cell);
                    gridPaneBoard.add(editableCell, column, row);
                }
            }
        }
    }

    private Label createBlockedCell() {
        Label label = new Label();
        label.setPrefSize(34, 34);
        label.getStyleClass().add("crossword-cell-blocked");
        return label;
    }

    private TextField createEditableCell(CrosswordCell cell) {
        TextField textField = new TextField();
        textField.setPrefSize(34, 34);
        textField.setAlignment(Pos.CENTER);
        textField.getStyleClass().add("crossword-cell");

        if (cell.getNumber() > 0) {
            textField.setPromptText(String.valueOf(cell.getNumber()));
        }

        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null || newValue.isEmpty()) {
                cell.setUserLetter(' ');
                return;
            }

            String value = newValue.toUpperCase();

            if (value.length() > 1) {
                value = value.substring(0, 1);
            }

            if (!value.matches("[A-Z]")) {
                textField.setText("");
                cell.setUserLetter(' ');
                return;
            }

            textField.setText(value);
            cell.setUserLetter(value.charAt(0));
        });

        return textField;
    }

    private void loadClues() {
        Crossword crossword = AppSession.getCurrentCrossword();

        if (crossword == null) {
            return;
        }

        ArrayList<String> clues = new ArrayList<>();

        for (WordPlacement placement : crossword.getPlacements()) {
            if (placement.getWord() == null || placement.getWord().getClue() == null) {
                continue;
            }

            String directionText = placement.getDirection() == Direction.HORIZONTAL ? "Horizontal" : "Vertical";

            String clueText = placement.getClueNumber()
                    + ". "
                    + placement.getWord().getClue().getDescription()
                    + " ("
                    + directionText
                    + ")";

            clues.add(clueText);
        }

        lstClues.setItems(FXCollections.observableArrayList(clues));
    }

    @FXML
    private void clearAnswers() {
        Crossword crossword = AppSession.getCurrentCrossword();

        if (crossword == null || crossword.getBoard() == null) {
            return;
        }

        CrosswordBoard board = crossword.getBoard();

        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                CrosswordCell cell = board.getCell(row, column);

                if (cell != null && !cell.isBlocked()) {
                    cell.setUserLetter(' ');
                }
            }
        }

        showBoard();
    }

    @FXML
    private void goToResults() {
        goTo(AppConstants.RESULT_VIEW);
    }

    @FXML
    private void goBackToGeneration() {
        goTo(AppConstants.CROSSWORD_GENERATION_VIEW);
    }
}