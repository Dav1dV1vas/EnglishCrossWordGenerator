package ec.edu.espoch.englishcrosswordgenerator.app;

import ec.edu.espoch.englishcrosswordgenerator.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);

        stage.setTitle(AppConfig.getAppName());
        stage.setMinWidth(AppConfig.getWindowWidth());
        stage.setMinHeight(AppConfig.getWindowHeight());
        stage.setResizable(true);

        SceneManager.changeScene(AppConfig.getInitialView());
    }

    public static void main(String[] args) {
        launch(args);
    }
}