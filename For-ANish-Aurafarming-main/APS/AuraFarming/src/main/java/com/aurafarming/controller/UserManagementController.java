package com.aurafarming.controller;

import com.aurafarming.model.enums.Role;
import com.aurafarming.model.nouns.UserAccount;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.SessionContext;
import com.aurafarming.services.UserManagementService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class UserManagementController {
    @FXML
    private TableView<UserAccount> usersTable;
    @FXML
    private TableColumn<UserAccount, String> colUsername;
    @FXML
    private TableColumn<UserAccount, Role> colRole;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ComboBox<Role> roleCombo;
    @FXML
    private Label statusLabel;

    private final UserManagementService service = new UserManagementService();

    @FXML
    public void initialize() {
        colUsername.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));
        colRole.setCellValueFactory(
                data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getRole()));
        roleCombo.getItems().setAll(Role.values());

        if (!SessionContext.isAdmin()) {
            usernameField.setDisable(true);
            passwordField.setDisable(true);
            roleCombo.setDisable(true);
            statusLabel.setText("Read-only: only Admin has full user control.");
        }
        refresh();
    }

    @FXML
    public void onCreateUser() {
        try {
            service.createUser(usernameField.getText(), passwordField.getText(), roleCombo.getValue(), null);
            statusLabel.setText("User created successfully.");
            refresh();
        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void onGoRegistration() {
        NavigationService.show("registration.fxml", "Aura Farming - Registration");
    }

    @FXML
    public void onGoReports() {
        NavigationService.show("reporting.fxml", "Aura Farming - Reporting");
    }

    @FXML
    public void onLogout() {
        SessionContext.clear();
        NavigationService.show("login.fxml", "Aura Farming - Login");
    }

    private void refresh() {
        usersTable.setItems(FXCollections.observableArrayList(service.allUsers()));
    }
}
