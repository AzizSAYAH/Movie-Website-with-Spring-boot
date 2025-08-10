package com.gestion. filmotheque.entities;
import jakarta.persistence.*;  // For JPA annotations
import lombok.*;
import java.util.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Categorie {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    @OneToMany(mappedBy = "categorie", cascade = CascadeType.PERSIST) // No CASCADE_REMOVE here
    List<Film> films;


}