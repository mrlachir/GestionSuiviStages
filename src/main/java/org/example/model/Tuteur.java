package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tuteur")
@Getter @Setter
public class Tuteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String email;

    // Relationship: A Tutor belongs to ONE Company
    @ManyToOne
    @JoinColumn(name = "entreprise_id", nullable = false)
    private Entreprise entreprise;

    public Tuteur() {}
    @Override
    public String toString() {
        return this.nom + " (" + this.entreprise.getNom() + ")"; // Shows "Name (Company)"
    }
}