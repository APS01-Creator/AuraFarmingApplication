package com.aurafarming.controller;

import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.District;
import com.aurafarming.model.nouns.MarketPrice;
import com.aurafarming.services.MarketPriceService;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.SessionContext;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Map;

public class MarketPricesController {
    @FXML
    private ComboBox<District> districtCombo;
    @FXML
    private ComboBox<CropType> cropCombo;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField priceField;
    @FXML
    private Label statusLabel;
    @FXML
    private TableView<MarketPrice> priceTable;
    @FXML
    private TableColumn<MarketPrice, String> colDistrict;
    @FXML
    private TableColumn<MarketPrice, String> colCrop;
    @FXML
    private TableColumn<MarketPrice, String> colDate;
    @FXML
    private TableColumn<MarketPrice, String> colPrice;
    @FXML
    private PieChart cropPieChart;
    @FXML
    private BarChart<String, Number> districtBarChart;

    private final MarketPriceService service = new MarketPriceService();

    @FXML
    public void initialize() {
        districtCombo.setItems(FXCollections.observableArrayList(District.values()));
        cropCombo.setItems(FXCollections.observableArrayList(CropType.values()));
        datePicker.setValue(LocalDate.now());

        colDistrict.setCellValueFactory(
                d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getDistrict().name()));
        colCrop.setCellValueFactory(
                d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getCropType().name()));
        colDate.setCellValueFactory(
                d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getDate().toString()));
        colPrice.setCellValueFactory(
                d -> new javafx.beans.property.SimpleStringProperty(String.valueOf(d.getValue().getPricePerQuintal())));

        if (SessionContext.isFarmer()) {
            districtCombo.setDisable(true);
            cropCombo.setDisable(true);
            datePicker.setDisable(true);
            priceField.setDisable(true);
            statusLabel.setText("Farmer view is read-only.");
        }
        refresh();
    }

    @FXML
    public void onSavePrice() {
        try {
            service.savePrice(districtCombo.getValue(), cropCombo.getValue(), datePicker.getValue(),
                    Double.parseDouble(priceField.getText()));
            statusLabel.setText("Price saved.");
            refresh();
        } catch (Exception ex) {
            statusLabel.setText(ex.getMessage());
        }
    }

    @FXML
    public void onGoReports() {
        NavigationService.show("reporting.fxml", "Aura Farming - Reporting");
    }

    @FXML
    public void onGoCropPlan() {
        NavigationService.show("crop_planning.fxml", "Aura Farming - Crop Planning");
    }

    private void refresh() {
        priceTable.setItems(FXCollections.observableArrayList(service.allPrices()));
        cropPieChart.getData().clear();
        for (Map.Entry<CropType, Long> item : service.cropDistribution().entrySet()) {
            cropPieChart.getData().add(new PieChart.Data(item.getKey().name(), item.getValue()));
        }

        districtBarChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<District, Double> item : service.avgPriceByDistrict().entrySet()) {
            series.getData().add(new XYChart.Data<>(item.getKey().name(), item.getValue()));
        }
        districtBarChart.getData().add(series);
    }
}
