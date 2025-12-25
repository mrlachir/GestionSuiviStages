package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Test DB (Optional)
        // testDatabase();

        try {
            // Load the Dashboard (MainView)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MainView.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 900, 600); // Window size
            primaryStage.setTitle("Gestion de Suivi des Stages");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("❌ Application failed to start: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // You can keep the testDatabase method here if you want...

    public static void main(String[] args) {
        launch(args);
    }
}