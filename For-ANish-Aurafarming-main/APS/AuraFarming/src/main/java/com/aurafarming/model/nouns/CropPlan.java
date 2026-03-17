package com.aurafarming.model.nouns;

import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.SeasonMonth;

import java.io.Serializable;

public class CropPlan implements Serializable {
    private String planId;
    private String farmerId;
    private CropType cropType;
    private SeasonMonth seasonMonth;
    private double estimatedYieldKg;

    public CropPlan() {
    }

    public CropPlan(String planId, String farmerId, CropType cropType, SeasonMonth seasonMonth,
            double estimatedYieldKg) {
        this.planId = planId;
        this.farmerId = farmerId;
        this.cropType = cropType;
        this.seasonMonth = seasonMonth;
        this.estimatedYieldKg = estimatedYieldKg;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public CropType getCropType() {
        return cropType;
    }

    public void setCropType(CropType cropType) {
        this.cropType = cropType;
    }

    public SeasonMonth getSeasonMonth() {
        return seasonMonth;
    }

    public void setSeasonMonth(SeasonMonth seasonMonth) {
        this.seasonMonth = seasonMonth;
    }

    public double getEstimatedYieldKg() {
        return estimatedYieldKg;
    }

    public void setEstimatedYieldKg(double estimatedYieldKg) {
        this.estimatedYieldKg = estimatedYieldKg;
    }
}
