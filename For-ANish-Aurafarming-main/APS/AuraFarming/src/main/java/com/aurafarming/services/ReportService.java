package com.aurafarming.services;

import com.aurafarming.dto.ExportPreviewDto;
import com.aurafarming.model.nouns.CropPlan;
import com.aurafarming.model.nouns.MarketPrice;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportService {
    private final CropPlanService cropPlanService = new CropPlanService();
    private final MarketPriceService marketPriceService = new MarketPriceService();
    private final FarmerService farmerService = new FarmerService();

    public ExportPreviewDto buildPreview() {
        StringBuilder out = new StringBuilder();
        out.append("Aura Farming Report\n");
        out.append("Generated: ").append(LocalDateTime.now()).append("\n\n");

        out.append("Farmer Count: ").append(farmerService.allFarmers().size()).append("\n");
        List<CropPlan> plans = cropPlanService.plansForCurrentUser();
        out.append("Visible Crop Plans: ").append(plans.size()).append("\n");
        List<MarketPrice> prices = marketPriceService.allPrices();
        out.append("Market Price Rows: ").append(prices.size()).append("\n");

        if (SessionContext.isFarmer()) {
            out.append("Scope: Self-only (farmer restrictions active)\n");
        } else if (SessionContext.isOfficer()) {
            out.append("Scope: Operational (officer restrictions active)\n");
        } else {
            out.append("Scope: Full admin\n");
        }

        return new ExportPreviewDto("Operational Summary", out.toString());
    }

    public Path exportPreview(ExportPreviewDto preview) {
        if (SessionContext.isFarmer()) {
            throw new IllegalStateException("Farmer cannot export full system reports.");
        }
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path path = AppPaths.EXPORT.resolve("report_" + stamp + ".txt");
        FileStoreUtil.writeText(path, preview.getContent());
        return path;
    }
}
