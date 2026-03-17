package com.aurafarming.controller;

import com.aurafarming.model.enums.District;
import com.aurafarming.services.FarmerService;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.SessionContext;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class RegistrationController {
    @FXML
    private TextField fullNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private ComboBox<District> districtCombo;
    @FXML
    private TextArea addressArea;
    @FXML
    private Label statusLabel;

    private final FarmerService farmerService = new FarmerService();

    @FXML
    public void initialize() {
        districtCombo.setItems(FXCollections.observableArrayList(District.values()));
        if (SessionContext.isFarmer()) {
            fullNameField.setDisable(true);
            phoneField.setDisable(true);
            districtCombo.setDisable(true);
            addressArea.setDisable(true);
            statusLabel.setText("Farmer role has self-view only on this screen.");
        }
    }

    @FXML
    public void onRegister() {
        try {
            var farmer = farmerService.registerFarmer(fullNameField.getText(), phoneField.getText(),
                    districtCombo.getValue(), addressArea.getText());
            statusLabel.setText("Farmer registered: " + farmer.getFarmerId());
        } catch (Exception ex) {
            statusLabel.setText(ex.getMessage());
        }
    }

    @FXML
    public void onBackLanding() {
        if (SessionContext.isAdmin()) {
            NavigationService.show("user_management.fxml", "Aura Farming - User Management");
        } else if (SessionContext.isOfficer()) {
            NavigationService.show("yield_logging.fxml", "Aura Farming - Yield Logging");
        } else {
            NavigationService.show("crop_planning.fxml", "Aura Farming - Crop Planning");
        }
    }
}
