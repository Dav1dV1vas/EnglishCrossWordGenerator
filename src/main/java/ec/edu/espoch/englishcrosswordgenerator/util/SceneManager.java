package ec.edu.espoch.englishcrosswordgenerator.util;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class SceneManager {

    private static Stage primaryStage;

    private SceneManager() {
    }

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    public static Stage getStage() {
        return primaryStage;
    }

    public static void changeScene(String fxmlPath) {
        if (primaryStage == null) {
            AlertUtil.showError("Error interno", "No se ha inicializado la ventana principal.");
            return;
        }

        try {
            URL fxmlUrl = SceneManager.class.getResource(fxmlPath);

            if (fxmlUrl == null) {
                AlertUtil.showError("Error de vista", "No se encontró el archivo FXML: " + fxmlPath);
                return;
            }

            Parent root = FXMLLoader.load(fxmlUrl);
            Scene scene = new Scene(root, AppConstants.WINDOW_WIDTH, AppConstants.WINDOW_HEIGHT);

            applyStyles(scene);

            primaryStage.setScene(scene);
            primaryStage.setTitle(AppConstants.APP_NAME);
            primaryStage.centerOnScreen();
            primaryStage.show();

        } catch (IOException e) {
            AlertUtil.showError("Error al cambiar de pantalla", e.getMessage());
        }
    }

    public static void applyStyles(Scene scene) {
        if (scene == null) {
            return;
        }

        URL cssUrl = SceneManager.class.getResource(AppConstants.STYLES_PATH);

        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
    }

    public static void closeApplication() {
        if (primaryStage != null) {
            primaryStage.close();
        }
    }
}