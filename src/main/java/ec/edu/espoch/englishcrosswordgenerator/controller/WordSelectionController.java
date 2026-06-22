package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import ec.edu.espoch.englishcrosswordgenerator.service.WordSelectionService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class WordSelectionController extends BaseController {

    @FXML
    private Label lblStoryTitle;

    @FXML
    private TextArea txtStoryContent;

    @FXML
    private ListView<WordItem> lstSuggestedWords;

    @FXML
    private ListView<WordItem> lstSelectedWords;

    @FXML
    private TextField txtManualWord;

    private final WordSelectionService wordSelectionService;
    private final ArrayList<WordItem> suggestedWords;
    private final ArrayList<WordItem> selectedWords;

    public WordSelectionController() {
        this.wordSelectionService = new WordSelectionService();
        this.suggestedWords = new ArrayList<>();
        this.selectedWords = new ArrayList<>();
    }

    @FXML
    @Override
    public void initialize() {
        Story story = AppSession.getCurrentStory();

        if (story == null) {
            showWarning("No hay una historia seleccionada.");
            return;
        }

        lblStoryTitle.setText(story.getTitle());
        txtStoryContent.setText(story.getContent());

        suggestedWords.clear();
        suggestedWords.addAll(wordSelectionService.extractSuggestedWords(story));

        selectedWords.clear();
        selectedWords.addAll(story.getSelectedWords());

        refreshLists();
    }

    @FXML
    private void selectWord() {
        WordItem word = lstSuggestedWords.getSelectionModel().getSelectedItem();
        Story story = AppSession.getCurrentStory();

        if (word == null) {
            showWarning("Seleccione una palabra sugerida.");
            return;
        }

        if (!selectedWords.contains(word)) {
            wordSelectionService.selectWord(story, word);
            selectedWords.add(word);
            refreshLists();
        }
    }

    @FXML
    private void addManualWord() {
        String manualWord = ValidationUtil.cleanWord(txtManualWord.getText());

        if (!ValidationUtil.isValidWord(manualWord)) {
            showWarning("Ingrese una palabra válida en inglés.");
            return;
        }

        WordItem word = new WordItem(0, manualWord, "");

        selectedWords.add(word);

        Story story = AppSession.getCurrentStory();
        if (story != null) {
            wordSelectionService.selectWord(story, word);
        }

        txtManualWord.clear();
        refreshLists();
    }

    @FXML
    private void removeSelectedWord() {
        WordItem word = lstSelectedWords.getSelectionModel().getSelectedItem();

        if (word == null) {
            showWarning("Seleccione una palabra para eliminar.");
            return;
        }

        selectedWords.remove(word);

        Story story = AppSession.getCurrentStory();
        if (story != null) {
            wordSelectionService.removeSelectedWord(story, word);
        }

        refreshLists();
    }

    @FXML
    private void goToClues() {
        if (selectedWords.isEmpty()) {
            showWarning("Debe seleccionar al menos una palabra.");
            return;
        }

        AppSession.setSelectedWords(selectedWords);
        goTo(AppConstants.CLUE_VIEW);
    }

    @FXML
    private void goBackToStory() {
        goTo(AppConstants.STORY_VIEW);
    }

    private void refreshLists() {
        lstSuggestedWords.setItems(FXCollections.observableArrayList(suggestedWords));
        lstSelectedWords.setItems(FXCollections.observableArrayList(selectedWords));
    }
}