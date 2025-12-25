package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "entreprise")
@Getter @Setter
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String ville;

    // One Company has many Tutors
    @OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL)
    private List<Tuteur> tuteurs;

    public Entreprise() {} // Default constructor

    public Entreprise(String nom, String ville) {
        this.nom = nom;
        this.ville = ville;
    }
    @Override
    public String toString() {
        return this.nom; // This makes the dropdown show "OCP" instead of weird code
    }
}