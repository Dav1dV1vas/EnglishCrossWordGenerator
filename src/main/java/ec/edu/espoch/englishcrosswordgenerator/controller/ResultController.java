package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.service.ResultValidationService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ResultController extends BaseController {

    @FXML
    private Label lblScore;

    @FXML
    private Label lblCorrectAnswers;

    @FXML
    private Label lblIncorrectAnswers;

    @FXML
    private Label lblFeedback;

    private final ResultValidationService validationService;

    public ResultController() {
        this.validationService = new ResultValidationService();
    }

    @FXML
    @Override
    public void initialize() {
        validateAnswers();
    }

    @FXML
    private void validateAnswers() {
        Crossword crossword = AppSession.getCurrentCrossword();

        if (crossword == null) {
            showWarning("No hay crucigrama para validar.");
            return;
        }

        double score = validationService.validateBoard(crossword);

        lblScore.setText(String.format("%.2f %%", score));
        lblCorrectAnswers.setText(String.valueOf(validationService.getCorrectAnswers()));
        lblIncorrectAnswers.setText(String.valueOf(validationService.getIncorrectAnswers()));
        lblFeedback.setText(validationService.getFeedback(score));
    }

    @FXML
    private void retryCrossword() {
        goTo(AppConstants.CROSSWORD_VIEW);
    }

    @FXML
    private void returnToMenu() {
        goTo(AppConstants.MAIN_MENU_VIEW);
    }
}