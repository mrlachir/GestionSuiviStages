package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stagiaire")
@Getter @Setter
public class Stagiaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(unique = true, nullable = false)
    private String email;

    // Default constructor
    public Stagiaire() {}

    public Stagiaire(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }
    @Override
    public String toString() {
        return this.nom; // Shows student name in dropdown
    }
}