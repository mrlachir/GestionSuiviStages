package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "evaluation")
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String critere;
    private Double note; // 0 to 20
    private Integer poids; // Weight

    @ManyToOne
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    public Evaluation() {}

    public Evaluation(String critere, Double note, Integer poids, Stage stage) {
        this.critere = critere;
        this.note = note;
        this.poids = poids;
        this.stage = stage;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCritere() { return critere; }
    public void setCritere(String critere) { this.critere = critere; }
    public Double getNote() { return note; }
    public void setNote(Double note) { this.note = note; }
    public Integer getPoids() { return poids; }
    public void setPoids(Integer poids) { this.poids = poids; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}