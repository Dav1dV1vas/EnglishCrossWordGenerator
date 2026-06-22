package ec.edu.espoch.englishcrosswordgenerator.dao.impl;

import ec.edu.espoch.englishcrosswordgenerator.dao.UserDAO;
import ec.edu.espoch.englishcrosswordgenerator.model.User;
import ec.edu.espoch.englishcrosswordgenerator.util.AppConstants;
import java.util.ArrayList;

public class UserDAOImpl implements UserDAO {

    private static final ArrayList<User> users = new ArrayList<>();

    static {
        users.add(new User(1, AppConstants.ADMIN_USER, AppConstants.ADMIN_PASSWORD, "ADMIN", true));
    }

    @Override
    public void save(User user) {
        if (user != null) {
            users.add(user);
        }
    }

    @Override
    public ArrayList<User> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public User findById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }

        return null;
    }

    @Override
    public User findByUsername(String username) {
        if (username == null) {
            return null;
        }

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return user;
            }
        }

        return null;
    }

    @Override
    public boolean validateCredentials(String username, String password) {
        User user = findByUsername(username);

        if (user == null) {
            return false;
        }

        return user.isActive() && user.getPassword().equals(password);
    }

    @Override
    public void update(User updatedUser) {
        if (updatedUser == null) {
            return;
        }

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == updatedUser.getId()) {
                users.set(i, updatedUser);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        users.removeIf(user -> user.getId() == id);
    }
}