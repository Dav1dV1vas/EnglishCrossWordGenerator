package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import ec.edu.espoch.englishcrosswordgenerator.util.SceneManager;
import javafx.fxml.FXML;

public class MainMenuController extends BaseController {

    @FXML
    private void openStories() {
        goTo(AppConstants.STORY_VIEW);
    }

    @FXML
    private void openCrossword() {
        if (AppSession.getCurrentCrossword() == null) {
            showWarning("Primero debe generar un crucigrama.");
            return;
        }

        goTo(AppConstants.CROSSWORD_VIEW);
    }

    @FXML
    private void openResults() {
        if (AppSession.getCurrentCrossword() == null) {
            showWarning("No hay un crucigrama disponible para validar.");
            return;
        }

        goTo(AppConstants.RESULT_VIEW);
    }

    @FXML
    private void openHelp() {
        String message = "Instrucciones:\n"
                + "1. Ingrese una historia en inglés.\n"
                + "2. Seleccione palabras importantes.\n"
                + "3. Cree pistas para cada palabra.\n"
                + "4. Genere el crucigrama.\n"
                + "5. Complete las respuestas y valide el resultado.";

        showInfo(message);
    }

    @FXML
    private void logout() {
        AppSession.clearSession();
        goTo(AppConstants.LOGIN_VIEW);
    }

    @FXML
    private void exitApplication() {
        SceneManager.closeApplication();
    }
}