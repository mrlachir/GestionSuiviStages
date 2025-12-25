package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.model.Entreprise;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EntrepriseController {

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtVille;

    @FXML
    private Label lblStatus;

    @FXML
    private void handleSave() {
        String nom = txtNom.getText();
        String ville = txtVille.getText();

        if (nom.isEmpty() || ville.isEmpty()) {
            lblStatus.setText("Remplissez tous les champs !");
            lblStatus.setStyle("-fx-text-fill: red;");
            return;
        }

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Entreprise entreprise = new Entreprise(nom, ville);
            session.persist(entreprise);

            transaction.commit();

            lblStatus.setText("Entreprise ajoutée !");
            lblStatus.setStyle("-fx-text-fill: green;");
            txtNom.clear();
            txtVille.clear();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            lblStatus.setText("Erreur: " + e.getMessage());
        } finally {
            session.close();
            factory.close();
        }
    }
}