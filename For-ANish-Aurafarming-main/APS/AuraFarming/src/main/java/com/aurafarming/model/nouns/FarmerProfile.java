package com.aurafarming.model.nouns;

import com.aurafarming.model.enums.District;

import java.io.Serializable;

public class FarmerProfile implements Serializable {
    private String farmerId;
    private String fullName;
    private String contactNumber;
    private District district;
    private String address;
    private boolean active;

    public FarmerProfile() {
    }

    public FarmerProfile(String farmerId, String fullName, String contactNumber, District district, String address,
            boolean active) {
        this.farmerId = farmerId;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.district = district;
        this.address = address;
        this.active = active;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public District getDistrict() {
        return district;
    }

    public void setDistrict(District district) {
        this.district = district;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
