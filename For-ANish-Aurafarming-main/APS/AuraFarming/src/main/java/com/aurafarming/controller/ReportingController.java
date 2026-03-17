package com.aurafarming.controller;

import com.aurafarming.dto.ExportPreviewDto;
import com.aurafarming.services.NavigationService;
import com.aurafarming.services.ReportService;
import com.aurafarming.services.SessionContext;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class ReportingController {
    @FXML
    private Label roleLabel;
    @FXML
    private TextArea previewArea;
    @FXML
    private Label exportStatus;

    private final ReportService reportService = new ReportService();
    private ExportPreviewDto currentPreview;

    @FXML
    public void initialize() {
        roleLabel.setText("Active role: " + SessionContext.getRole());
        onPreview();
    }

    @FXML
    public void onPreview() {
        try {
            currentPreview = reportService.buildPreview();
            previewArea.setText(currentPreview.getContent());
            exportStatus.setText("Preview generated. Review before export.");
        } catch (Exception ex) {
            exportStatus.setText(ex.getMessage());
        }
    }

    @FXML
    public void onExport() {
        try {
            var file = reportService.exportPreview(currentPreview);
            exportStatus.setText("Exported: " + file);
        } catch (Exception ex) {
            exportStatus.setText(ex.getMessage());
        }
    }

    @FXML
    public void onGoMarket() {
        NavigationService.show("market_prices.fxml", "Aura Farming - Market Prices");
    }

    @FXML
    public void onGoYield() {
        NavigationService.show("yield_logging.fxml", "Aura Farming - Yield Logging");
    }

    @FXML
    public void onGoUser() {
        NavigationService.show("user_management.fxml", "Aura Farming - User Management");
    }
}
