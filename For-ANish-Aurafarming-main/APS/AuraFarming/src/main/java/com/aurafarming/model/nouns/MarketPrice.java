package com.aurafarming.model.nouns;

import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.District;

import java.io.Serializable;
import java.time.LocalDate;

public class MarketPrice implements Serializable {
    private District district;
    private CropType cropType;
    private LocalDate date;
    private double pricePerQuintal;

    public MarketPrice() {
    }

    public MarketPrice(District district, CropType cropType, LocalDate date, double pricePerQuintal) {
        this.district = district;
        this.cropType = cropType;
        this.date = date;
        this.pricePerQuintal = pricePerQuintal;
    }

    public District getDistrict() {
        return district;
    }

    public void setDistrict(District district) {
        this.district = district;
    }

    public CropType getCropType() {
        return cropType;
    }

    public void setCropType(CropType cropType) {
        this.cropType = cropType;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getPricePerQuintal() {
        return pricePerQuintal;
    }

    public void setPricePerQuintal(double pricePerQuintal) {
        this.pricePerQuintal = pricePerQuintal;
    }
}
