package com.aurafarming.dto;

import com.aurafarming.model.enums.District;

public class FarmerSummaryDto {
    private final String farmerId;
    private final String fullName;
    private final District district;
    private final String status;

    public FarmerSummaryDto(String farmerId, String fullName, District district, String status) {
        this.farmerId = farmerId;
        this.fullName = fullName;
        this.district = district;
        this.status = status;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public String getFullName() {
        return fullName;
    }

    public District getDistrict() {
        return district;
    }

    public String getStatus() {
        return status;
    }
}
