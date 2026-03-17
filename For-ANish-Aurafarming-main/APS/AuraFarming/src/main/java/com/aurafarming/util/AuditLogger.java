package com.aurafarming.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AuditLogger {
    private static final AuditLogger INSTANCE = new AuditLogger();

    private AuditLogger() {
    }

    public static AuditLogger getInstance() {
        return INSTANCE;
    }

    public synchronized void log(String actor, String action) {
        String line = "[" + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "] " + actor + " -> "
                + action + System.lineSeparator();
        FileStoreUtil.appendText(AppPaths.AUDIT_FILE, line);
    }
}
