package ec.edu.espoch.englishcrosswordgenerator.controller;

import ec.edu.espoch.englishcrosswordgenerator.service.AuthService;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import ec.edu.espoch.englishcrosswordgenerator.util.AppSession;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController extends BaseController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblStatus;

    private final AuthService authService;

    public LoginController() {
        this.authService = new AuthService();
    }

    @FXML
    private void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (!ValidationUtil.areFieldsFilled(username, password)) {
            lblStatus.setText("Please enter username and password.");
            showWarning("Debe ingresar el usuario y la contraseña.");
            return;
        }

        boolean validLogin = authService.login(username, password);

        if (validLogin) {
            AppSession.clearSession();
            lblStatus.setText("Login successful.");
            goTo(AppConstants.MAIN_MENU_VIEW);
        } else {
            lblStatus.setText("Invalid credentials.");
            showError("Usuario o contraseña incorrectos.");
        }
    }

    @FXML
    private void clearFields() {
        txtUsername.clear();
        txtPassword.clear();
        lblStatus.setText("");
        txtUsername.requestFocus();
    }
}