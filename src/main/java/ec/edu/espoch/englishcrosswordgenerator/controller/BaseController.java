package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.util.AlertUtil;
import ec.edu.espoch.englishcrosswordgenerator.util.SceneManager;

public abstract class BaseController {

    public void initialize() {
    }

    protected void showInfo(String message) {
        AlertUtil.showInfo("Información", message);
    }

    protected void showWarning(String message) {
        AlertUtil.showWarning("Advertencia", message);
    }

    protected void showError(String message) {
        AlertUtil.showError("Error", message);
    }

    protected void goTo(String fxmlPath) {
        SceneManager.changeScene(fxmlPath);
    }
}