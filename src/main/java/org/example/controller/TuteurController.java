package org.example.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.model.Entreprise;
import org.example.model.Tuteur;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class TuteurController {

    @FXML private TextField txtNom;
    @FXML private TextField txtEmail;
    @FXML private ComboBox<Entreprise> cmbEntreprise;
    @FXML private Label lblStatus;

    // This runs automatically when the screen opens
    public void initialize() {
        loadEntreprises();
    }

    private void loadEntreprises() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();

        try {
            // Get all companies from Database
            List<Entreprise> list = session.createQuery("from Entreprise", Entreprise.class).list();

            // Fill the Dropdown
            cmbEntreprise.setItems(FXCollections.observableArrayList(list));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }

    @FXML
    private void handleSave() {
        String nom = txtNom.getText();
        String email = txtEmail.getText();
        Entreprise selectedEntreprise = cmbEntreprise.getValue();

        if (nom.isEmpty() || selectedEntreprise == null) {
            lblStatus.setText("Nom et Entreprise sont obligatoires !");
            lblStatus.setStyle("-fx-text-fill: red;");
            return;
        }

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Tuteur tuteur = new Tuteur();
            tuteur.setNom(nom);
            tuteur.setEmail(email);
            tuteur.setEntreprise(selectedEntreprise); // Linking the Foreign Key!

            session.persist(tuteur);

            transaction.commit();
            lblStatus.setText("Tuteur enregistré avec succès !");
            lblStatus.setStyle("-fx-text-fill: green;");

            txtNom.clear();
            txtEmail.clear();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            lblStatus.setText("Erreur : " + e.getMessage());
        } finally {
            session.close();
            factory.close();
        }
    }
}