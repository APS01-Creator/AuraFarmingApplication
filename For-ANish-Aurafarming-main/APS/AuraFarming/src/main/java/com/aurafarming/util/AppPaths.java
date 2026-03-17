package com.aurafarming.util;

import java.nio.file.Path;

public final class AppPaths {
    private AppPaths() {
    }

    public static final Path ROOT = Path.of("APS", "AuraFarming");
    public static final Path DATA = ROOT.resolve("data storage");
    public static final Path EXPORT = ROOT.resolve("export results");

    public static final Path USERS_FILE = DATA.resolve("users.dat");
    public static final Path FARMERS_FILE = DATA.resolve("farmers.dat");
    public static final Path CROP_PLANS_FILE = DATA.resolve("crop_plans.dat");
    public static final Path YIELD_LOGS_FILE = DATA.resolve("yield_logs.dat");
    public static final Path PRICES_FILE = DATA.resolve("market_prices.csv");
    public static final Path AUDIT_FILE = DATA.resolve("audit_log.txt");
}
