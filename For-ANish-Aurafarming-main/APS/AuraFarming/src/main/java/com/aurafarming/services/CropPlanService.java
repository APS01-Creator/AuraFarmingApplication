package com.aurafarming.services;

import com.aurafarming.dao.CropPlanDao;
import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.SeasonMonth;
import com.aurafarming.model.nouns.CropPlan;
import com.aurafarming.util.AuditLogger;

import java.util.*;
import java.util.stream.Collectors;

public class CropPlanService {
    private final CropPlanDao cropPlanDao = new CropPlanDao();

    private static final Map<CropType, Set<SeasonMonth>> RULES = new EnumMap<>(CropType.class);

    static {
        RULES.put(CropType.RICE, EnumSet.of(SeasonMonth.ASHADH, SeasonMonth.SHRAWAN, SeasonMonth.BHADRA));
        RULES.put(CropType.MAIZE, EnumSet.of(SeasonMonth.BAISAKH, SeasonMonth.JESTHA, SeasonMonth.ASHADH));
        RULES.put(CropType.WHEAT, EnumSet.of(SeasonMonth.KARTIK, SeasonMonth.MANGSIR, SeasonMonth.POUSH));
        RULES.put(CropType.MUSTARD, EnumSet.of(SeasonMonth.ASHWIN, SeasonMonth.KARTIK, SeasonMonth.MANGSIR));
        RULES.put(CropType.VEGETABLES, EnumSet.allOf(SeasonMonth.class));
    }

    public CropPlan createPlan(String farmerId, CropType cropType, SeasonMonth seasonMonth, double estimatedYield) {
        if (!(SessionContext.isAdmin() || SessionContext.isOfficer() || SessionContext.isFarmer())) {
            throw new IllegalStateException("Unauthorized role.");
        }
        if (SessionContext.isFarmer() && !Objects.equals(SessionContext.getLinkedFarmerId(), farmerId)) {
            throw new IllegalStateException("Farmer can only create self-scope plans.");
        }
        CropPlan plan = new CropPlan("CP-" + UUID.randomUUID().toString().substring(0, 8), farmerId, cropType,
                seasonMonth, estimatedYield);
        cropPlanDao.save(plan);
        AuditLogger.getInstance().log(SessionContext.getUsername(), "Created crop plan " + plan.getPlanId());
        return plan;
    }

    public boolean isSeasonSuitable(CropType cropType, SeasonMonth seasonMonth) {
        return RULES.getOrDefault(cropType, Collections.emptySet()).contains(seasonMonth);
    }

    public List<CropPlan> plansForCurrentUser() {
        List<CropPlan> all = cropPlanDao.findAll();
        if (SessionContext.isFarmer()) {
            return all.stream().filter(x -> Objects.equals(x.getFarmerId(), SessionContext.getLinkedFarmerId()))
                    .collect(Collectors.toList());
        }
        return all;
    }
}
