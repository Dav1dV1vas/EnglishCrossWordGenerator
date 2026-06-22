package ec.edu.espoch.englishcrosswordgenerator.util;

public final class AppConstants {

    private AppConstants() {
    }

    public static final String APP_NAME = "English Crossword Generator";

    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 650;

    public static final String ADMIN_USER = "ADMIN";
    public static final String ADMIN_PASSWORD = "admin123";

    public static final String LOGIN_VIEW = "/view/LoginView.fxml";
    public static final String MAIN_MENU_VIEW = "/view/MainMenuView.fxml";
    public static final String STORY_VIEW = "/view/StoryView.fxml";
    public static final String WORD_SELECTION_VIEW = "/view/WordSelectionView.fxml";
    public static final String CLUE_VIEW = "/view/ClueView.fxml";
    public static final String CROSSWORD_GENERATION_VIEW = "/view/CrosswordGenerationView.fxml";
    public static final String CROSSWORD_VIEW = "/view/CrosswordView.fxml";
    public static final String RESULT_VIEW = "/view/ResultView.fxml";

    public static final String STYLES_PATH = "/css/styles.css";

    public static final String IMG_BACKGROUND = "/img/background.png";
    public static final String IMG_LOGO = "/img/logo.png";
    public static final String IMG_USER_ICON = "/img/user-icon.png";

    public static final int DEFAULT_BOARD_ROWS = 15;
    public static final int DEFAULT_BOARD_COLUMNS = 15;

    public static final int MIN_WORD_LENGTH = 3;
    public static final int MAX_WORD_LENGTH = 15;
}