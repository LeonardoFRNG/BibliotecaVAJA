/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author leonardodicaprio
 */
public class User {
    private Integer id;
    private String username;
    private String password;
    private String rol;
    private boolean isActive;

    public User() {
    }

    public User(String username, String password, String rol, boolean isActive) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.isActive = isActive;
    }

    public User(Integer id, String username, String password, String rol, boolean isActive) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.rol = rol;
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

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isIsActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }
    
    
}
