package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.model.Stagiaire;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.io.IOException;
import java.util.List;

public class StagiaireListController {

    @FXML
    private TableView<Stagiaire> tableStagiaires;

    @FXML
    private TableColumn<Stagiaire, Long> colId;

    @FXML
    private TableColumn<Stagiaire, String> colNom;

    @FXML
    private TableColumn<Stagiaire, String> colEmail;

    public void initialize() {
        // 1. Link the Table Columns to the Entity fields (getNom, getEmail)
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        // 2. Load data automatically when the screen opens
        loadData();
    }

    @FXML
    private void loadData() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();

        try {
            // HQL Query (Hibernate Query Language)
            List<Stagiaire> list = session.createQuery("from Stagiaire", Stagiaire.class).list();

            // Convert to JavaFX ObservableList
            ObservableList<Stagiaire> data = FXCollections.observableArrayList(list);
            tableStagiaires.setItems(data);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }

    @FXML
    private void openAddForm() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/StagiaireForm.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Ajouter Stagiaire");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}