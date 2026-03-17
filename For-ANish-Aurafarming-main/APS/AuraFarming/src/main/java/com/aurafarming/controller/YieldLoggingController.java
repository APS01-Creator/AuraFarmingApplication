package com.aurafarming.controller;

import com.aurafarming.model.nouns.YieldLog;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.SessionContext;
import com.aurafarming.services.YieldService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class YieldLoggingController {
    @FXML
    private TextField farmerIdField;
    @FXML
    private TextField cropPlanIdField;
    @FXML
    private TextField actualYieldField;
    @FXML
    private Label statusLabel;
    @FXML
    private TableView<YieldLog> logTable;
    @FXML
    private TableColumn<YieldLog, String> colLogId;
    @FXML
    private TableColumn<YieldLog, String> colFarmerId;
    @FXML
    private TableColumn<YieldLog, String> colPlanId;
    @FXML
    private TableColumn<YieldLog, String> colYield;

    private final YieldService yieldService = new YieldService();

    @FXML
    public void initialize() {
        colLogId.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getLogId()));
        colFarmerId.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFarmerId()));
        colPlanId.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCropPlanId()));
        colYield.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(data.getValue().getActualYieldKg())));

        if (SessionContext.isFarmer()) {
            farmerIdField.setText(SessionContext.getLinkedFarmerId());
            farmerIdField.setDisable(true);
            cropPlanIdField.setDisable(true);
            actualYieldField.setDisable(true);
            statusLabel.setText("Read-only output display for farmer role.");
        }
        refresh();
    }

    @FXML
    public void onLogYield() {
        try {
            yieldService.logYield(farmerIdField.getText(), cropPlanIdField.getText(),
                    Double.parseDouble(actualYieldField.getText()));
            statusLabel.setText("Yield logged successfully.");
            refresh();
        } catch (Exception ex) {
            statusLabel.setText(ex.getMessage());
        }
    }

    @FXML
    public void onGoCropPlan() {
        NavigationService.show("crop_planning.fxml", "Aura Farming - Crop Planning");
    }

    @FXML
    public void onGoUserManagement() {
        NavigationService.show("user_management.fxml", "Aura Farming - User Management");
    }

    @FXML
    public void onGoReports() {
        NavigationService.show("reporting.fxml", "Aura Farming - Reporting");
    }

    private void refresh() {
        logTable.setItems(FXCollections.observableArrayList(yieldService.logsForCurrentUser()));
    }
}
