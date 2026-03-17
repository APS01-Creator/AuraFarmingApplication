package com.aurafarming.services;

import com.aurafarming.dao.YieldLogDao;
import com.aurafarming.model.nouns.YieldLog;
import com.aurafarming.util.AuditLogger;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

public class YieldService {
    private final YieldLogDao yieldLogDao = new YieldLogDao();

    public YieldLog logYield(String farmerId, String cropPlanId, double actualYieldKg) {
        if (!(SessionContext.isAdmin() || SessionContext.isOfficer())) {
            throw new IllegalStateException("Only admin/officer can log yield.");
        }
        YieldLog log = new YieldLog("YL-" + UUID.randomUUID().toString().substring(0, 8), farmerId, cropPlanId,
                actualYieldKg, LocalDate.now());
        yieldLogDao.save(log);
        AuditLogger.getInstance().log(SessionContext.getUsername(), "Logged yield " + log.getLogId());
        return log;
    }

    public List<YieldLog> logsForCurrentUser() {
        if (SessionContext.isFarmer()) {
            return yieldLogDao.findAll().stream()
                    .filter(x -> Objects.equals(x.getFarmerId(), SessionContext.getLinkedFarmerId()))
                    .collect(Collectors.toList());
        }
        return yieldLogDao.findAll();
    }
}
