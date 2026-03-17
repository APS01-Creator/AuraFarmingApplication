package com.aurafarming.controller;

import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.SeasonMonth;
import com.aurafarming.model.nouns.CropPlan;
import com.aurafarming.services.CropPlanService;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.SessionContext;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CropPlanningController {
    @FXML
    private TextField farmerIdField;
    @FXML
    private ComboBox<CropType> cropCombo;
    @FXML
    private ComboBox<SeasonMonth> seasonCombo;
    @FXML
    private TextField estimatedYieldField;
    @FXML
    private Label advisoryLabel;
    @FXML
    private TableView<CropPlan> plansTable;
    @FXML
    private TableColumn<CropPlan, String> colPlanId;
    @FXML
    private TableColumn<CropPlan, String> colFarmerId;
    @FXML
    private TableColumn<CropPlan, String> colCrop;
    @FXML
    private TableColumn<CropPlan, String> colSeason;

    private final CropPlanService service = new CropPlanService();

    @FXML
    public void initialize() {
        cropCombo.setItems(FXCollections.observableArrayList(CropType.values()));
        seasonCombo.setItems(FXCollections.observableArrayList(SeasonMonth.values()));

        colPlanId.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPlanId()));
        colFarmerId.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFarmerId()));
        colCrop.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCropType().name()));
        colSeason.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSeasonMonth().toString()));

        if (SessionContext.isFarmer()) {
            farmerIdField.setText(SessionContext.getLinkedFarmerId());
            farmerIdField.setDisable(true);
            advisoryLabel.setText("Read-only scope: your own crop plans only.");
        }
        refresh();
    }

    @FXML
    public void onCreatePlan() {
        try {
            double yield = Double.parseDouble(estimatedYieldField.getText());
            CropPlan plan = service.createPlan(farmerIdField.getText(), cropCombo.getValue(), seasonCombo.getValue(),
                    yield);
            boolean suitable = service.isSeasonSuitable(plan.getCropType(), plan.getSeasonMonth());
            advisoryLabel
                    .setText((suitable ? "Suitable season ✅" : "Season mismatch ⚠") + " for " + plan.getCropType());
            refresh();
        } catch (Exception ex) {
            advisoryLabel.setText(ex.getMessage());
        }
    }

    @FXML
    public void onGoYieldLogging() {
        NavigationService.show("yield_logging.fxml", "Aura Farming - Yield Logging");
    }

    @FXML
    public void onGoMarket() {
        NavigationService.show("market_prices.fxml", "Aura Farming - Market Prices");
    }

    @FXML
    public void onGoReports() {
        NavigationService.show("reporting.fxml", "Aura Farming - Reporting");
    }

    private void refresh() {
        plansTable.setItems(FXCollections.observableArrayList(service.plansForCurrentUser()));
    }
}
