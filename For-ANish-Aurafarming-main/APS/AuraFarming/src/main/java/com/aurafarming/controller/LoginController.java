package com.aurafarming.controller;

import com.aurafarming.services.AuthService;
import com.aurafarming.services.RoleLandingService;
import com.aurafarming.services.SessionContext;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label statusLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void onLogin() {
        try {
            authService.login(usernameField.getText(), passwordField.getText()).ifPresentOrElse(user -> {
                SessionContext.setSession(user.getUsername(), user.getRole(), user.getLinkedFarmerId());
                RoleLandingService.goToDefaultLanding(user.getRole());
            }, () -> statusLabel.setText("Invalid credentials."));
        } catch (Exception ex) {
            statusLabel.setText("Login failed: " + ex.getMessage());
        }
    }
}
