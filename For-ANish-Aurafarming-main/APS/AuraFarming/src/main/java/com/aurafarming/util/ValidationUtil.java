package com.aurafarming.util;

public final class ValidationUtil {
    private ValidationUtil() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidPhone(String value) {
        return value != null && value.matches("\\d{10,15}");
    }

    public static String normalizeName(String name) {
        return name == null ? "" : name.trim().toLowerCase().replaceAll("\\s+", " ");
    }
}
