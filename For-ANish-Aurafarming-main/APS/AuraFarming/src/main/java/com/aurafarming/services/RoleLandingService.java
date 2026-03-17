package com.aurafarming.services;

import com.aurafarming.model.enums.Role;

public final class RoleLandingService {
    private RoleLandingService() {
    }

    public static void goToDefaultLanding(Role role) {
        if (role == Role.ADMIN) {
            NavigationService.show("user_management.fxml", "Aura Farming - User Management");
            return;
        }
        if (role == Role.OFFICER) {
            NavigationService.show("yield_logging.fxml", "Aura Farming - Yield Logging");
            return;
        }
        NavigationService.show("crop_planning.fxml", "Aura Farming - Crop Planning");
    }
}
