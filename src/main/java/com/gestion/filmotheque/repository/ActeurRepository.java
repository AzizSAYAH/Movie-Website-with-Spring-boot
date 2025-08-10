package com.gestion.filmotheque.repository;

import com.gestion.filmotheque.entities.Acteur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActeurRepository extends JpaRepository<Acteur, Integer> {
    
}
