package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Clue;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.service.ClueService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ClueController extends BaseController {

    @FXML
    private ListView<WordItem> lstWords;

    @FXML
    private TextField txtSelectedWord;

    @FXML
    private TextArea txtClue;

    private final ClueService clueService;
    private ArrayList<WordItem> selectedWords;
    private WordItem currentWord;

    public ClueController() {
        this.clueService = new ClueService();
    }

    @FXML
    @Override
    public void initialize() {
        selectedWords = AppSession.getSelectedWords();

        lstWords.setItems(FXCollections.observableArrayList(selectedWords));

        lstWords.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            saveClueForWord(oldValue);
            showSelectedWord(newValue);
        });
    }

    private void showSelectedWord(WordItem word) {
        currentWord = word;

        if (word == null) {
            txtSelectedWord.clear();
            txtClue.clear();
            return;
        }

        txtSelectedWord.setText(word.getWord());

        if (word.getClue() != null) {
            txtClue.setText(word.getClue().getDescription());
        } else {
            txtClue.clear();
        }
    }

    @FXML
    private void saveClueForSelectedWord() {
        WordItem selectedWord = lstWords.getSelectionModel().getSelectedItem();

        if (selectedWord == null) {
            showWarning("Seleccione una palabra.");
            return;
        }

        boolean saved = saveClueForWord(selectedWord);

        if (saved) {
            showInfo("Pista guardada correctamente.");
        }
    }

    private boolean saveClueForWord(WordItem word) {
        if (word == null) {
            return false;
        }

        String clueText = txtClue.getText();

        if (ValidationUtil.isEmpty(clueText)) {
            return false;
        }

        if (!ValidationUtil.isValidClue(clueText)) {
            return false;
        }

        int hintNumber = selectedWords.indexOf(word) + 1;

        Clue clue = new Clue(hintNumber, clueText.trim(), hintNumber);
        word.setClue(clue);

        clueService.addClue(word.getWord(), clueText.trim());

        return true;
    }

    @FXML
    private void goToGeneration() {
        saveClueForWord(currentWord);

        if (!allWordsHaveClues()) {
            showWarning("Todas las palabras deben tener una pista antes de generar el crucigrama.");
            return;
        }

        AppSession.setSelectedWords(selectedWords);
        goTo(AppConstants.CROSSWORD_GENERATION_VIEW);
    }

    @FXML
    private void goBackToWordSelection() {
        saveClueForWord(currentWord);
        AppSession.setSelectedWords(selectedWords);
        goTo(AppConstants.WORD_SELECTION_VIEW);
    }

    private boolean allWordsHaveClues() {
        if (selectedWords == null || selectedWords.isEmpty()) {
            return false;
        }

        for (WordItem word : selectedWords) {
            if (word == null) {
                return false;
            }

            if (word.getClue() == null) {
                return false;
            }

            if (ValidationUtil.isEmpty(word.getClue().getDescription())) {
                return false;
            }
        }

        return true;
    }
}