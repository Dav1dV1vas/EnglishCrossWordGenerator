package ec.edu.espoch.englishcrosswordgenerator.dao;

import ec.edu.espoch.englishcrosswordgenerator.model.User;

public interface UserDAO extends GenericDAO<User> {

    User findByUsername(String username);

    boolean validateCredentials(String username, String password);
}