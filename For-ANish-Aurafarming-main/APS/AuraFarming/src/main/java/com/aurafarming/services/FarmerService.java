package com.aurafarming.services;

import com.aurafarming.dao.FarmerDao;
import com.aurafarming.dto.FarmerSummaryDto;
import com.aurafarming.model.enums.District;
import com.aurafarming.model.nouns.FarmerProfile;
import com.aurafarming.util.AuditLogger;
import com.aurafarming.util.ValidationUtil;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class FarmerService {
    private final FarmerDao farmerDao = new FarmerDao();

    public List<FarmerSummaryDto> summaries() {
        return farmerDao.findAll().stream()
                .map(x -> new FarmerSummaryDto(x.getFarmerId(), x.getFullName(), x.getDistrict(),
                        x.isActive() ? "ACTIVE" : "INACTIVE"))
                .collect(Collectors.toList());
    }

    public List<FarmerProfile> allFarmers() {
        return farmerDao.findAll();
    }

    public FarmerProfile registerFarmer(String fullName, String phone, District district, String address) {
        if (!(SessionContext.isAdmin() || SessionContext.isOfficer())) {
            throw new IllegalStateException("Only admin or officer can register farmers.");
        }
        if (ValidationUtil.isBlank(fullName) || ValidationUtil.isBlank(address) || district == null
                || !ValidationUtil.isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid farmer input.");
        }

        String normalized = ValidationUtil.normalizeName(fullName);
        boolean duplicate = farmerDao.findAll().stream()
                .anyMatch(x -> ValidationUtil.normalizeName(x.getFullName()).equals(normalized)
                        && x.getContactNumber().equals(phone));
        if (duplicate) {
            throw new IllegalArgumentException("Duplicate farmer detected.");
        }

        FarmerProfile profile = new FarmerProfile("F-" + UUID.randomUUID().toString().substring(0, 8), fullName.trim(),
                phone, district, address.trim(), true);
        farmerDao.save(profile);
        AuditLogger.getInstance().log(SessionContext.getUsername(), "Registered farmer " + profile.getFarmerId());
        return profile;
    }

    public void deactivateFarmer(String farmerId) {
        if (!(SessionContext.isAdmin() || SessionContext.isOfficer())) {
            throw new IllegalStateException("Only admin or officer can deactivate farmer records.");
        }
        FarmerProfile profile = farmerDao.findById(farmerId)
                .orElseThrow(() -> new IllegalArgumentException("Farmer not found."));
        profile.setActive(false);
        farmerDao.update(profile);
        AuditLogger.getInstance().log(SessionContext.getUsername(), "Deactivated farmer " + farmerId);
    }
}
