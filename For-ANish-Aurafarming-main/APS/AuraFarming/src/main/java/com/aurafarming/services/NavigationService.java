package com.aurafarming.services;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public final class NavigationService {
    private static Stage stage;

    private NavigationService() {
    }

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        stage.setMinWidth(1000);
        stage.setMinHeight(650);
    }

    public static void show(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(NavigationService.class.getResource("/com/aurafarming/view/" + fxml));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets()
                    .add(NavigationService.class.getResource("/com/aurafarming/style/app.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load view: " + fxml, e);
        }
    }
}
