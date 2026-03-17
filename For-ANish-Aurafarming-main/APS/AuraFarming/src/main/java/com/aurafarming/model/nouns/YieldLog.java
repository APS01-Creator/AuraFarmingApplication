package com.aurafarming.model.nouns;

import java.io.Serializable;
import java.time.LocalDate;

public class YieldLog implements Serializable {
    private String logId;
    private String farmerId;
    private String cropPlanId;
    private double actualYieldKg;
    private LocalDate logDate;

    public YieldLog() {
    }

    public YieldLog(String logId, String farmerId, String cropPlanId, double actualYieldKg, LocalDate logDate) {
        this.logId = logId;
        this.farmerId = farmerId;
        this.cropPlanId = cropPlanId;
        this.actualYieldKg = actualYieldKg;
        this.logDate = logDate;
    }

    public String getLogId() {
        return logId;
    }

    public void setLogId(String logId) {
        this.logId = logId;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getCropPlanId() {
        return cropPlanId;
    }

    public void setCropPlanId(String cropPlanId) {
        this.cropPlanId = cropPlanId;
    }

    public double getActualYieldKg() {
        return actualYieldKg;
    }

    public void setActualYieldKg(double actualYieldKg) {
        this.actualYieldKg = actualYieldKg;
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    public void setLogDate(LocalDate logDate) {
        this.logDate = logDate;
    }
}
