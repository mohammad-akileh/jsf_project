package com.example.jsf_project;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("helloBean")
@RequestScoped
public class HelloBean implements Serializable {
    private String userName;
    private String password;
    private String message;
    private String fullName;
    private String email;
    private String phone;

    public void signUp() {
        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(fullName, email, phone, userName, password);
        if (success) {
            this.message = "Registration successful! You can now login.";
        } else {
            this.message = "Registration failed. Username or Email might already exist.";
        }
    }

    public void login() {
        UserDAO dao = new UserDAO();
        if (dao.validateLogin(userName, password)) {
            this.message = "Welcome back, " + userName + "!";
        } else {
            this.message = "Error: Invalid credentials or account doesn't exist.";
        }
    }


    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}