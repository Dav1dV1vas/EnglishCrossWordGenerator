package ec.edu.espoch.englishcrosswordgenerator.app;

import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;

public final class AppConfig {

    private AppConfig() {
    }

    public static String getAppName() {
        return AppConstants.APP_NAME;
    }

    public static int getWindowWidth() {
        return AppConstants.WINDOW_WIDTH;
    }

    public static int getWindowHeight() {
        return AppConstants.WINDOW_HEIGHT;
    }

    public static String getInitialView() {
        return AppConstants.LOGIN_VIEW;
    }

    public static String getStylePath() {
        return AppConstants.STYLES_PATH;
    }
}