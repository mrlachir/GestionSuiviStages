package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.model.Stagiaire;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StagiaireController {

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtEmail;

    @FXML
    private Label lblStatus;

    @FXML
    private void handleSave() {
        String nom = txtNom.getText();
        String email = txtEmail.getText();

        if (nom.isEmpty() || email.isEmpty()) {
            lblStatus.setText("Veuillez remplir tous les champs !");
            lblStatus.setStyle("-fx-text-fill: red;");
            return;
        }

        // --- HIBERNATE SAVE LOGIC ---
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Stagiaire stagiaire = new Stagiaire(nom, email);
            session.persist(stagiaire); // Saves the object to the database

            transaction.commit();

            lblStatus.setText("Succès ! Stagiaire enregistré.");
            lblStatus.setStyle("-fx-text-fill: green;");

            // Clear fields
            txtNom.clear();
            txtEmail.clear();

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