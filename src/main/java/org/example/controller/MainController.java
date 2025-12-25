package org.example.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Callback;
import org.example.model.Stage;
import org.example.service.PDFService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainController {

    @FXML
    private StackPane contentArea;

    // Compteurs pour les statistiques
    private int countPlanifie = 0;
    private int countEnCours = 0;
    private int countTermine = 0;
    private int countAnnule = 0;

    public void initialize() {
        showHome();
    }

    @FXML
    private void showHome() {
        contentArea.getChildren().clear();

        // 1. MISE À JOUR AUTOMATIQUE DES STATUTS (The new logic)
        updateStageStatuses();

        // 2. Chargement des données
        ObservableList<Stage> originalData = loadStagesFromDB();
        FilteredList<Stage> filteredData = new javafx.collections.transformation.FilteredList<>(originalData, p -> true);

        // 3. Barre de Recherche
        TextField searchField = new TextField();
        searchField.setPromptText("🔍 Rechercher (Stagiaire, Entreprise, Statut)...");
        searchField.setStyle("-fx-padding: 10; -fx-border-color: #bdc3c7; -fx-background-radius: 5;");
        searchField.setPrefWidth(300);

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(stage -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lowerFilter = newVal.toLowerCase();
                if (stage.getStagiaire().getNom().toLowerCase().contains(lowerFilter)) return true;
                if (stage.getTuteur().getEntreprise().getNom().toLowerCase().contains(lowerFilter)) return true;
                return stage.getStatut().toLowerCase().contains(lowerFilter);
            });
        });

        // 4. Mise en page (Layout)
        VBox dashboardBox = new VBox(20);
        dashboardBox.setStyle("-fx-padding: 30; -fx-background-color: #f4f6f8;");

        // --- SECTION HAUTE : STATS & GRAPHIQUE ---
        HBox topSection = new HBox(20);
        topSection.setPrefHeight(250);

        // GRAPHIQUE : Performance Moyenne
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Entreprise");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Note Moyenne (/20)");
        yAxis.setAutoRanging(false);
        yAxis.setLowerBound(0);
        yAxis.setUpperBound(20);

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Performance Moyenne par Entreprise");
        barChart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        Map<String, Double> performanceStats = loadCompanyPerformance();
        for (Map.Entry<String, Double> entry : performanceStats.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        barChart.getData().add(series);

        // Cartes Statistiques (Mise à jour avec "Planifié")
        VBox statsBox = new VBox(10);
        statsBox.getChildren().addAll(
                createStatCard("Planifiés", countPlanifie, "#95a5a6"), // Gris
                createStatCard("En Cours", countEnCours, "#2196F3"),   // Bleu
                createStatCard("Terminés", countTermine, "#4CAF50"),   // Vert
                createStatCard("Annulés", countAnnule, "#F44336")      // Rouge
        );

        topSection.getChildren().addAll(statsBox, barChart);
        HBox.setHgrow(barChart, Priority.ALWAYS);

        // --- TABLEAU ---
        TableView<Stage> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-color: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");

        // Alerte Visuelle (Ligne Rouge si retard)
        table.setRowFactory(tv -> new TableRow<Stage>() {
            @Override
            protected void updateItem(Stage item, boolean empty) {
                super.updateItem(item, empty);
                if (item != null && !empty &&
                        item.getDateFin() != null &&
                        item.getDateFin().isBefore(LocalDate.now()) &&
                        "En cours".equals(item.getStatut())) {

                    if (!getStyleClass().contains("alert-row")) getStyleClass().add("alert-row");
                } else {
                    getStyleClass().remove("alert-row");
                }
            }
        });

        // --- COLONNES ---

        // 1. Stagiaire
        TableColumn<Stage, String> colStagiaire = new TableColumn<>("Stagiaire");
        colStagiaire.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStagiaire().getNom()));

        // 2. Entreprise
        TableColumn<Stage, String> colEntreprise = new TableColumn<>("Entreprise");
        colEntreprise.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTuteur().getEntreprise().getNom()));

        // 3. Date Début (NEW)
        TableColumn<Stage, String> colDateDebut = new TableColumn<>("Date Début");
        colDateDebut.setCellValueFactory(cell -> {
            if (cell.getValue().getDateDebut() != null) return new SimpleStringProperty(cell.getValue().getDateDebut().toString());
            else return new SimpleStringProperty("--");
        });

        // 4. Date Fin
        TableColumn<Stage, String> colDateFin = new TableColumn<>("Date Fin");
        colDateFin.setCellValueFactory(cell -> {
            if (cell.getValue().getDateFin() != null) return new SimpleStringProperty(cell.getValue().getDateFin().toString());
            else return new SimpleStringProperty("--");
        });

        // 5. Statut
        TableColumn<Stage, String> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatut()));

        // 6. Actions
        TableColumn<Stage, Void> colAction = new TableColumn<>("Actions");
        colAction.setMinWidth(180);
        colAction.setCellFactory(createActionCellFactory());

        // Ajouter les colonnes
        table.getColumns().addAll(colStagiaire, colEntreprise, colDateDebut, colDateFin, colStatut, colAction);
        table.setItems(filteredData);

        // En-tête
        HBox headerBox = new HBox(20);
        Label titleLabel = new Label("Détails des Stages");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        headerBox.getChildren().addAll(titleLabel, searchField);
        headerBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        dashboardBox.getChildren().addAll(topSection, headerBox, table);
        contentArea.getChildren().add(dashboardBox);
    }

    // --- LOGIQUE METIER : MISE A JOUR AUTOMATIQUE DES STATUTS ---
    private void updateStageStatuses() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            List<Stage> stages = session.createQuery("from Stage", Stage.class).list();
            LocalDate today = LocalDate.now();

            for (Stage s : stages) {
                // Règle 1 : Si le stage est déjà annulé, on ne touche à rien
                if ("Annulé".equals(s.getStatut())) {
                    continue;
                }

                // Vérification des dates (null safety)
                if (s.getDateDebut() != null && s.getDateFin() != null) {

                    // Règle 2 : Avant la date de début -> "Planifié"
                    if (today.isBefore(s.getDateDebut())) {
                        if (!"Planifié".equals(s.getStatut())) {
                            s.setStatut("Planifié");
                            session.merge(s);
                        }
                    }
                    // Règle 3 : Entre début et fin -> "En cours"
                    else if ((today.isEqual(s.getDateDebut()) || today.isAfter(s.getDateDebut())) &&
                            (today.isEqual(s.getDateFin()) || today.isBefore(s.getDateFin()))) {
                        if (!"En cours".equals(s.getStatut())) {
                            s.setStatut("En cours");
                            session.merge(s);
                        }
                    }
                    // Règle 4 : Après la date de fin -> "Terminé"
                    else if (today.isAfter(s.getDateFin())) {
                        if (!"Terminé".equals(s.getStatut())) {
                            s.setStatut("Terminé");
                            session.merge(s);
                        }
                    }
                }
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }

    // --- FACTORY BOUTONS ---
    private Callback<TableColumn<Stage, Void>, TableCell<Stage, Void>> createActionCellFactory() {
        return param -> new TableCell<>() {
            private final Button btnCancel = new Button("✖");
            private final Button btnPrint = new Button("🖨");
            private final Button btnDetails = new Button("📝");
            private final HBox pane = new HBox(8, btnDetails, btnPrint, btnCancel);

            {
                btnCancel.setStyle("-fx-background-color: #ffcccc; -fx-text-fill: red; -fx-font-weight: bold; -fx-cursor: hand;");
                btnCancel.setTooltip(new Tooltip("Annuler"));
                btnCancel.setOnAction(e -> cancelStage(getTableView().getItems().get(getIndex())));

                btnPrint.setStyle("-fx-background-color: #e3f2fd; -fx-text-fill: #2196F3; -fx-font-weight: bold; -fx-cursor: hand;");
                btnPrint.setTooltip(new Tooltip("PDF Convention"));
                btnPrint.setOnAction(e -> printPDF(getTableView().getItems().get(getIndex())));

                btnDetails.setStyle("-fx-background-color: #fff3e0; -fx-text-fill: #e67e22; -fx-font-weight: bold; -fx-cursor: hand;");
                btnDetails.setTooltip(new Tooltip("Détails"));
                btnDetails.setOnAction(e -> openStageDetails(getTableView().getItems().get(getIndex())));
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Stage s = getTableView().getItems().get(getIndex());
                    // On ne peut annuler que si ce n'est pas déjà Annulé ou Terminé
                    boolean canCancel = !"Annulé".equals(s.getStatut()) && !"Terminé".equals(s.getStatut());
                    btnCancel.setDisable(!canCancel);
                    setGraphic(pane);
                }
            }
        };
    }

    // --- ACTIONS LOGIC ---
    private void openStageDetails(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/StageDetail.fxml"));
            Parent root = loader.load();
            StageDetailController controller = loader.getController();
            controller.setStage(stage);
            javafx.stage.Stage window = new javafx.stage.Stage();
            window.setTitle("Détails: " + stage.getStagiaire().getNom());
            window.setScene(new javafx.scene.Scene(root));
            window.show();
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void printPDF(Stage stage) {
        PDFService pdfService = new PDFService();
        String filename = "Convention_" + stage.getStagiaire().getNom().replaceAll("\\s+", "_") + ".pdf";
        pdfService.generateConvention(stage, filename);
        try {
            java.io.File file = new java.io.File(filename);
            if (file.exists()) java.awt.Desktop.getDesktop().open(file);
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void cancelStage(Stage stage) {
        if (!confirmDialog("Confirmation", "Voulez-vous vraiment annuler ce stage ?")) return;
        // Cela force le statut à "Annulé" et la mise à jour automatique l'ignorera ensuite
        updateStageStatus(stage, "Annulé");
    }

    private void updateStageStatus(Stage stage, String newStatus) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            stage.setStatut(newStatus);
            session.merge(stage);
            tx.commit();
            showHome(); // Refresh
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        } finally { session.close(); factory.close(); }
    }

    // --- DATA LOADING ---
    private ObservableList<Stage> loadStagesFromDB() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        List<Stage> list = null;
        // Reset counters
        countPlanifie = 0; countEnCours = 0; countTermine = 0; countAnnule = 0;
        try {
            list = session.createQuery("from Stage", Stage.class).list();
            for (Stage s : list) {
                switch (s.getStatut()) {
                    case "Planifié" -> countPlanifie++;
                    case "En cours" -> countEnCours++;
                    case "Terminé" -> countTermine++;
                    case "Annulé" -> countAnnule++;
                }
            }
        } finally { session.close(); factory.close(); }
        return list != null ? FXCollections.observableArrayList(list) : FXCollections.observableArrayList();
    }

    private Map<String, Double> loadCompanyPerformance() {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Map<String, Double> finalStats = new HashMap<>();
        try {
            List<Stage> stages = session.createQuery(
                    "select distinct s from Stage s left join fetch s.evaluations left join fetch s.tuteur t left join fetch t.entreprise", Stage.class).list();
            Map<String, java.util.List<Double>> rawScores = new HashMap<>();
            for (Stage s : stages) {
                if (s.getTuteur() != null && s.getTuteur().getEntreprise() != null && !s.getEvaluations().isEmpty()) {
                    String company = s.getTuteur().getEntreprise().getNom();
                    rawScores.putIfAbsent(company, new java.util.ArrayList<>());
                    rawScores.get(company).add(s.calculateAverageGrade());
                }
            }
            for (Map.Entry<String, java.util.List<Double>> entry : rawScores.entrySet()) {
                double sum = 0;
                for (double d : entry.getValue()) sum += d;
                finalStats.put(entry.getKey(), entry.getValue().isEmpty() ? 0 : sum / entry.getValue().size());
            }
        } finally { session.close(); factory.close(); }
        return finalStats;
    }

    private VBox createStatCard(String title, int count, String color) {
        VBox card = new VBox(5);
        card.setStyle("-fx-background-color: " + color + "; -fx-padding: 10; -fx-background-radius: 8; -fx-min-width: 120;");
        Label l1 = new Label(String.valueOf(count)); l1.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label l2 = new Label(title); l2.setStyle("-fx-font-size: 12px; -fx-text-fill: white;");
        card.getChildren().addAll(l1, l2);
        return card;
    }

    private boolean confirmDialog(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title); alert.setHeaderText(null); alert.setContentText(content);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    @FXML private void openStagiaires() { loadView("/view/StagiaireList.fxml"); }
    @FXML private void openEntreprises() { loadView("/view/EntrepriseForm.fxml"); }
    @FXML private void openTuteurs() { loadView("/view/TuteurForm.fxml"); }
    @FXML private void openStages() { loadView("/view/StageForm.fxml"); }

    private void loadView(String path) {
        try {
            URL url = getClass().getResource(path);
            if (url == null) return;
            Parent view = new FXMLLoader(url).load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (IOException e) { e.printStackTrace(); }
    }
}