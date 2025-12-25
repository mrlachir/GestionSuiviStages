package org.example.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.model.Evaluation;
import org.example.model.Jalon;
import org.example.model.Rapport;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class StageDetailController {

    private org.example.model.Stage currentStage; // The disconnected stage
    private org.example.model.Stage activeStage;  // The connected stage (with data)

    // UI Components
    @FXML private Label lblTitle;
    @FXML private Label lblSubtitle;
    @FXML private Label lblMoyenne;

    // Tab: Jalons
    @FXML private TextField txtJalonTitre;
    @FXML private DatePicker dpJalonDate;
    @FXML private TableView<Jalon> tableJalons;
    @FXML private TableColumn<Jalon, String> colJalonTitre;
    @FXML private TableColumn<Jalon, String> colJalonDate;

    // Tab: Evaluations
    @FXML private TextField txtEvalCritere;
    @FXML private TextField txtEvalNote;
    @FXML private TextField txtEvalPoids;
    @FXML private TableView<Evaluation> tableEvaluations;
    @FXML private TableColumn<Evaluation, String> colEvalCritere;
    @FXML private TableColumn<Evaluation, String> colEvalNote;
    @FXML private TableColumn<Evaluation, String> colEvalPoids;

    // Tab: Rapports
    @FXML private TextField txtRapportUrl;
    @FXML private TableView<Rapport> tableRapports;
    @FXML private TableColumn<Rapport, String> colRapportDate;
    @FXML private TableColumn<Rapport, String> colRapportUrl;

    // --- SETUP ---
    public void setStage(org.example.model.Stage stage) {
        this.currentStage = stage;
        // FIX: Reload the stage to get the lists (Jalons, Grades) from DB
        reloadStageFromDB();
        loadAllData();
    }

    private void reloadStageFromDB() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        try {
            // Re-fetch the stage using the ID
            this.activeStage = session.get(org.example.model.Stage.class, currentStage.getId());

            // Force Hibernate to load the lists while session is open
            Hibernate.initialize(this.activeStage.getJalons());
            Hibernate.initialize(this.activeStage.getEvaluations());
            Hibernate.initialize(this.activeStage.getRapports());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }

    private void loadAllData() {
        if (activeStage == null) return;

        // 1. Header Info
        lblTitle.setText("Détails du Stage #" + activeStage.getId());
        lblSubtitle.setText("Stagiaire: " + activeStage.getStagiaire().getNom() + " | Entreprise: " + activeStage.getTuteur().getEntreprise().getNom());

        // 2. Jalons Data
        colJalonTitre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitre()));
        colJalonDate.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDate().toString()));
        tableJalons.setItems(FXCollections.observableArrayList(activeStage.getJalons()));

        // 3. Evaluations Data
        colEvalCritere.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCritere()));
        colEvalNote.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getNote())));
        colEvalPoids.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPoids())));
        tableEvaluations.setItems(FXCollections.observableArrayList(activeStage.getEvaluations()));
        updateMoyenneDisplay();

        // 4. Rapports Data
        colRapportDate.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDateDepot().toString()));
        colRapportUrl.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUrl()));
        tableRapports.setItems(FXCollections.observableArrayList(activeStage.getRapports()));
    }

    // --- ACTIONS: ADD DATA ---

    @FXML
    private void addJalon() {
        if (txtJalonTitre.getText().isEmpty() || dpJalonDate.getValue() == null) {
            showAlert("Erreur", "Veuillez remplir le titre et la date.");
            return;
        }
        // Save to DB
        Jalon jalon = new Jalon(txtJalonTitre.getText(), dpJalonDate.getValue(), activeStage); // Use activeStage for ID link
        saveEntity(jalon);

        // Update UI
        activeStage.getJalons().add(jalon);
        tableJalons.getItems().add(jalon);
        txtJalonTitre.clear(); dpJalonDate.setValue(null);
    }

    @FXML
    private void addEvaluation() {
        try {
            String critere = txtEvalCritere.getText();
            if (critere.isEmpty()) throw new Exception("Critère vide");
            double note = Double.parseDouble(txtEvalNote.getText());
            int poids = Integer.parseInt(txtEvalPoids.getText());

            if (note < 0 || note > 20) {
                showAlert("Note Invalide", "La note doit être comprise entre 0 et 20.");
                return;
            }

            Evaluation eval = new Evaluation(critere, note, poids, activeStage);
            saveEntity(eval);

            activeStage.getEvaluations().add(eval);
            tableEvaluations.getItems().add(eval);
            updateMoyenneDisplay();

            txtEvalCritere.clear(); txtEvalNote.clear(); txtEvalPoids.clear();

        } catch (Exception e) {
            showAlert("Erreur de Saisie", "Vérifiez que la note et le coefficient sont des chiffres valides.");
        }
    }

    @FXML
    private void addRapport() {
        if (txtRapportUrl.getText().isEmpty()) return;

        Rapport rapport = new Rapport(txtRapportUrl.getText(), LocalDate.now(), activeStage);
        saveEntity(rapport);

        activeStage.getRapports().add(rapport);
        tableRapports.getItems().add(rapport);
        txtRapportUrl.clear();
    }

    @FXML
    private void closeWindow() {
        Stage stage = (Stage) lblTitle.getScene().getWindow();
        stage.close();
    }

    // --- HELPERS ---

    private void updateMoyenneDisplay() {
        double avg = activeStage.calculateAverageGrade();
        lblMoyenne.setText(String.format("%.2f / 20", avg));

        if (avg < 10) lblMoyenne.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 24px; -fx-font-weight: bold;"); // Red if fail
        else lblMoyenne.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 24px; -fx-font-weight: bold;"); // Green if pass
    }

    private void saveEntity(Object entity) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            showAlert("Erreur Base de Données", e.getMessage());
        } finally {
            session.close();
            factory.close();
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}