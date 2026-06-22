package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.service.CrosswordService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class CrosswordGenerationController extends BaseController {

    @FXML
    private ListView<WordItem> lstWords;

    @FXML
    private Label lblStatus;

    private final CrosswordService crosswordService;

    public CrosswordGenerationController() {
        this.crosswordService = new CrosswordService();
    }

    @FXML
    @Override
    public void initialize() {
        ArrayList<WordItem> words = AppSession.getSelectedWords();
        lstWords.setItems(FXCollections.observableArrayList(words));
        lblStatus.setText("Ready to generate crossword.");
    }

    @FXML
    private void generateCrossword() {
        ArrayList<WordItem> words = AppSession.getSelectedWords();

        if (words == null || words.isEmpty()) {
            showWarning("No hay palabras seleccionadas.");
            return;
        }

        Crossword crossword = crosswordService.createCrossword(words);

        if (crossword.getWords().isEmpty()) {
            lblStatus.setText("Crossword could not be generated.");
            showWarning("No se pudo generar el crucigrama con las palabras seleccionadas.");
            return;
        }

        crosswordService.saveCrossword(crossword);
        AppSession.setCurrentCrossword(crossword);

        lblStatus.setText("Crossword generated successfully.");
        showInfo("Crucigrama generado correctamente.");
    }

    @FXML
    private void previewCrossword() {
        if (AppSession.getCurrentCrossword() == null) {
            showWarning("Primero debe generar el crucigrama.");
            return;
        }

        goTo(AppConstants.CROSSWORD_VIEW);
    }

    @FXML
    private void goBackToClues() {
        goTo(AppConstants.CLUE_VIEW);
    }
}