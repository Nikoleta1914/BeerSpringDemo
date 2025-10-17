package com.telerikacademy.web.springdemo.models;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDto {

    private int id;

    @NotNull(message = "Username can`t be empty")
    @Size(min = 2, max = 20, message = "Username should be between 2 end 20 symbols")
    private String username;

    @NotNull(message = "Password can`t be empty")
    private String password;

    @NotNull(message = "First name can`t be empty")
    @Size(min = 2, max = 20, message = "First name should be between 2 end 20 symbols")
    private String firstName;

    @NotNull(message = "Last name can`t be empty")
    @Size(min = 2, max = 20, message = "Last name should be between 2 end 20 symbols")
    private String lastName;

    private String email;
    private boolean isAdmin;

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }
}
