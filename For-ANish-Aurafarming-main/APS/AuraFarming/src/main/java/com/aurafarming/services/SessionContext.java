package com.aurafarming.services;

import com.aurafarming.model.enums.Role;

public final class SessionContext {
    private static String username;
    private static Role role;
    private static String linkedFarmerId;

    private SessionContext() {
    }

    public static void setSession(String user, Role userRole, String farmerId) {
        username = user;
        role = userRole;
        linkedFarmerId = farmerId;
    }

    public static String getUsername() {
        return username;
    }

    public static Role getRole() {
        return role;
    }

    public static String getLinkedFarmerId() {
        return linkedFarmerId;
    }

    public static boolean isAdmin() {
        return role == Role.ADMIN;
    }

    public static boolean isOfficer() {
        return role == Role.OFFICER;
    }

    public static boolean isFarmer() {
        return role == Role.FARMER;
    }

    public static void clear() {
        username = null;
        role = null;
        linkedFarmerId = null;
    }
}
