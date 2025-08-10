package com.gestion.filmotheque.repository;

import com.gestion.filmotheque.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    // Derived query to search for films by title (complete or partial match)
    List<Film> findByTitreContaining(String titre);
    List<Film> findByCategorieId(int categorieId);
    Film findByTitre(String titre);
}
