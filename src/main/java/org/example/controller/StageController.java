package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import org.example.model.Stage;
import org.example.model.Stagiaire;
import org.example.model.Tuteur;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class StageController {

    @FXML private ComboBox<Stagiaire> cmbStagiaire;
    @FXML private ComboBox<Tuteur> cmbTuteur;
    @FXML private DatePicker dpDebut;
    @FXML private DatePicker dpFin;
    @FXML private Label lblStatus;

    public void initialize() {
        loadData();
    }

    private void loadData() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();

        try {
            // Load Students
            List<Stagiaire> students = session.createQuery("from Stagiaire", Stagiaire.class).list();
            cmbStagiaire.setItems(FXCollections.observableArrayList(students));

            // Load Tutors
            List<Tuteur> tutors = session.createQuery("from Tuteur", Tuteur.class).list();
            cmbTuteur.setItems(FXCollections.observableArrayList(tutors));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }

    @FXML
    private void handleSave() {
        Stagiaire selectedStudent = cmbStagiaire.getValue();
        Tuteur selectedTutor = cmbTuteur.getValue();
        LocalDate debut = dpDebut.getValue();
        LocalDate fin = dpFin.getValue();

        if (selectedStudent == null || selectedTutor == null || debut == null) {
            lblStatus.setText("Veuillez remplir les champs obligatoires !");
            lblStatus.setStyle("-fx-text-fill: red;");
            return;
        }

        // --- SAVE TO DATABASE ---
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Stage stage = new Stage();
            stage.setStagiaire(selectedStudent);
            stage.setTuteur(selectedTutor);
            stage.setDateDebut(debut);
            stage.setDateFin(fin);
            stage.setStatut("En cours"); // Default status

            session.persist(stage);

            transaction.commit();
            lblStatus.setText("Stage créé avec succès !");
            lblStatus.setStyle("-fx-text-fill: green;");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            lblStatus.setText("Erreur : " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}