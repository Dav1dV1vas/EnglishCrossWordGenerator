package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.dao.UserDAO;
import ec.edu.espoch.englishcrosswordgenerator.dao.impl.UserDAOImpl;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;

public class AuthService {

    private final UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAOImpl();
    }

    public boolean login(String username, String password) {
        if (!ValidationUtil.isValidUsername(username) || !ValidationUtil.isValidPassword(password)) {
            return false;
        }

        return userDAO.validateCredentials(username.trim(), password.trim());
    }

    public void logout() {
    }
}