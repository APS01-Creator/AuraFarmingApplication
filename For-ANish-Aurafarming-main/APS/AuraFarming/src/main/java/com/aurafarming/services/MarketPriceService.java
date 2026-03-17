package com.aurafarming.services;

import com.aurafarming.dao.MarketPriceDao;
import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.District;
import com.aurafarming.model.nouns.MarketPrice;
import com.aurafarming.util.AuditLogger;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MarketPriceService {
    private final MarketPriceDao marketPriceDao = new MarketPriceDao();

    public void savePrice(District district, CropType cropType, LocalDate date, double price) {
        if (!(SessionContext.isAdmin() || SessionContext.isOfficer())) {
            throw new IllegalStateException("Only admin/officer can manage market prices.");
        }
        marketPriceDao.update(new MarketPrice(district, cropType, date, price));
        AuditLogger.getInstance().log(SessionContext.getUsername(),
                "Saved market price for " + district + " " + cropType);
    }

    public List<MarketPrice> allPrices() {
        return marketPriceDao.findAll().stream().sorted(Comparator.comparing(MarketPrice::getDate))
                .collect(Collectors.toList());
    }

    public Map<CropType, Long> cropDistribution() {
        return allPrices().stream().collect(Collectors.groupingBy(MarketPrice::getCropType, Collectors.counting()));
    }

    public Map<District, Double> avgPriceByDistrict() {
        return allPrices().stream().collect(Collectors.groupingBy(MarketPrice::getDistrict,
                Collectors.averagingDouble(MarketPrice::getPricePerQuintal)));
    }
}
