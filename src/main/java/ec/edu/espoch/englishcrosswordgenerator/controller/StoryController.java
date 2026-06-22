package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Difficulty;
import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import ec.edu.espoch.englishcrosswordgenerator.service.StoryService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class StoryController extends BaseController {

    @FXML
    private TextField txtTitle;

    @FXML
    private TextArea txtContent;

    @FXML
    private ComboBox<Difficulty> cmbDifficulty;

    @FXML
    private ListView<Story> lstStories;

    private final StoryService storyService;

    public StoryController() {
        this.storyService = new StoryService();
    }

    @FXML
    @Override
    public void initialize() {
        cmbDifficulty.setItems(FXCollections.observableArrayList(Difficulty.values()));
        cmbDifficulty.setValue(Difficulty.EASY);
        loadStories();
    }

    @FXML
    private void saveStory() {
        String title = txtTitle.getText();
        String content = txtContent.getText();

        if (!ValidationUtil.isValidStory(title, content)) {
            showWarning("Debe ingresar un título y una historia en inglés.");
            return;
        }

        Difficulty difficulty = cmbDifficulty.getValue();

        Story story = new Story(0, title.trim(), content.trim(), difficulty);
        storyService.saveStory(story);

        AppSession.setCurrentStory(story);

        loadStories();
        showInfo("Historia guardada correctamente.");
    }

    @FXML
    private void loadSelectedStory() {
        Story selectedStory = lstStories.getSelectionModel().getSelectedItem();

        if (selectedStory == null) {
            showWarning("Seleccione una historia de la lista.");
            return;
        }

        txtTitle.setText(selectedStory.getTitle());
        txtContent.setText(selectedStory.getContent());
        cmbDifficulty.setValue(selectedStory.getLevel());

        AppSession.setCurrentStory(selectedStory);
    }

    @FXML
    private void clearForm() {
        txtTitle.clear();
        txtContent.clear();
        cmbDifficulty.setValue(Difficulty.EASY);
        txtTitle.requestFocus();
    }

    @FXML
    private void goToWordSelection() {
        Story currentStory = AppSession.getCurrentStory();

        if (currentStory == null) {
            String title = txtTitle.getText();
            String content = txtContent.getText();

            if (!ValidationUtil.isValidStory(title, content)) {
                showWarning("Primero debe ingresar o seleccionar una historia.");
                return;
            }

            currentStory = new Story(0, title.trim(), content.trim(), cmbDifficulty.getValue());
            storyService.saveStory(currentStory);
            AppSession.setCurrentStory(currentStory);
        }

        goTo(AppConstants.WORD_SELECTION_VIEW);
    }

    @FXML
    private void goBackToMenu() {
        goTo(AppConstants.MAIN_MENU_VIEW);
    }

    private void loadStories() {
        ArrayList<Story> stories = storyService.getStories();
        lstStories.setItems(FXCollections.observableArrayList(stories));
    }
}