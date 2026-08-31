package model;

public class User {
    private Integer id;
    private String username;
    private String password;
    private String role; // Cambiado de 'rol' a 'role'
    private boolean isActive;

    public User() {
    }

    public User(String username, String password, String role, boolean isActive) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }

    public User(Integer id, String username, String password, String role, boolean isActive) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() { // Coincide con Main.java
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isActive() { // Coincide con UserServiceImpl (!user.isActive())
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}