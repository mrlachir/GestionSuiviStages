package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stage")
public class Stage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut; // "En cours", "Terminé", "Annulé"

    // --- RELATIONSHIPS (PARENTS) ---
    @ManyToOne
    @JoinColumn(name = "stagiaire_id", nullable = false)
    private Stagiaire stagiaire;

    @ManyToOne
    @JoinColumn(name = "tuteur_id", nullable = false)
    private Tuteur tuteur;

    // --- NEW RELATIONSHIPS (CHILDREN) ---
    // These lists hold the details for Phase 2

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Jalon> jalons = new ArrayList<>();

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Evaluation> evaluations = new ArrayList<>();

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Rapport> rapports = new ArrayList<>();

    // --- CONSTRUCTORS ---
    public Stage() {}

    public Stage(Stagiaire stagiaire, Tuteur tuteur, LocalDate dateDebut, LocalDate dateFin) {
        this.stagiaire = stagiaire;
        this.tuteur = tuteur;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = "En cours"; // Default status
    }

    // --- GETTERS & SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Stagiaire getStagiaire() { return stagiaire; }
    public void setStagiaire(Stagiaire stagiaire) { this.stagiaire = stagiaire; }

    public Tuteur getTuteur() { return tuteur; }
    public void setTuteur(Tuteur tuteur) { this.tuteur = tuteur; }

    // --- GETTERS FOR LISTS ---
    public List<Jalon> getJalons() { return jalons; }
    public void setJalons(List<Jalon> jalons) { this.jalons = jalons; }

    public List<Evaluation> getEvaluations() { return evaluations; }
    public void setEvaluations(List<Evaluation> evaluations) { this.evaluations = evaluations; }

    public List<Rapport> getRapports() { return rapports; }
    public void setRapports(List<Rapport> rapports) { this.rapports = rapports; }

    // --- HELPER METHODS (Optional but useful) ---
    // Calculates the weighted average grade for this internship
    public double calculateAverageGrade() {
        if (evaluations == null || evaluations.isEmpty()) return 0.0;

        double totalScore = 0.0;
        int totalWeight = 0;

        for (Evaluation eval : evaluations) {
            totalScore += eval.getNote() * eval.getPoids();
            totalWeight += eval.getPoids();
        }

        return totalWeight > 0 ? totalScore / totalWeight : 0.0;
    }
}