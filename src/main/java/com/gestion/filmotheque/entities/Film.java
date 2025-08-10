package com.gestion.filmotheque.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)  // Ensure the title is unique and not null
    private String titre;

    private String description;
    private int anneeparution;
    private String photo;
    @ManyToOne
    @JoinColumn(name = "categorie_id") // Définit la clé étrangère
    private Categorie categorie;

    @ManyToMany
    @JoinTable(
            name = "film_acteurs",  // Nom de la table intermédiaire
            joinColumns = @JoinColumn(name = "film_id"),  // Clé étrangère pour Film
            inverseJoinColumns = @JoinColumn(name = "acteur_id") // Clé étrangère pour Acteur
    )
    private List<Acteur> acteurs;
}
