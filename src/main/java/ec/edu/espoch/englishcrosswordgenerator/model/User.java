package ec.edu.espoch.englishcrosswordgenerator.model;

public class User extends BaseEntity {

    private String username;
    private String password;
    private String role;
    private boolean active;

    public User() {
        super();
    }

    public User(int id, String username, String password, String role, boolean active) {
        super(id);
        this.username = username;
        this.password = password;
        this.role = role;
        this.active = active;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
        updateTimestamp();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
        updateTimestamp();
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
        updateTimestamp();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        updateTimestamp();
    }
}