package com.aurafarming;

import com.aurafarming.dao.UserDao;
import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.District;
import com.aurafarming.model.enums.Role;
import com.aurafarming.model.nouns.UserAccount;
import com.aurafarming.services.NavigationService;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;
import com.aurafarming.util.HashUtil;
import javafx.application.Application;
import javafx.stage.Stage;

import java.nio.file.Files;
import java.time.LocalDate;

public class AuraFarmingApplication extends Application {

    @Override
    public void start(Stage primaryStage) {
        seedIfNeeded();
        NavigationService.init(primaryStage);
        NavigationService.show("login.fxml", "Aura Farming - Login");
    }

    private static void seedIfNeeded() {
        try {
            Files.createDirectories(AppPaths.DATA);
            Files.createDirectories(AppPaths.EXPORT);
        } catch (Exception e) {
            throw new RuntimeException("Failed to prepare directories", e);
        }

        UserDao dao = new UserDao();
        if (dao.findAll().isEmpty()) {
            dao.save(new UserAccount("admin", HashUtil.sha256("admin123"), Role.ADMIN, null));
            dao.save(new UserAccount("officer", HashUtil.sha256("officer123"), Role.OFFICER, null));
            dao.save(new UserAccount("farmer1", HashUtil.sha256("farmer123"), Role.FARMER, "F-SEED-001"));
        }

        if (FileStoreUtil.readTextLines(AppPaths.PRICES_FILE).isEmpty()) {
            String csv = "district,crop,date,price\n" +
                    District.CHITWAN + "," + CropType.RICE + "," + LocalDate.now().minusDays(2) + ",3500\n" +
                    District.DANG + "," + CropType.MAIZE + "," + LocalDate.now().minusDays(1) + ",2900\n" +
                    District.RUPANDEHI + "," + CropType.WHEAT + "," + LocalDate.now() + ",4100\n";
            FileStoreUtil.writeText(AppPaths.PRICES_FILE, csv);
        }
    }

}
