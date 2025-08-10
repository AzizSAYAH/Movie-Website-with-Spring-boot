package com.gestion.filmotheque.service;

import com.gestion.filmotheque.entities.Acteur;
import java.util.List;

public interface IServiceActeur {
    Acteur createActeur(Acteur acteur);
    Acteur findActeurById(int id);
    List<Acteur> findAllActeurs();
    Acteur updateActeur(Acteur acteur);
    void deleteActeur(int id);

    // New method to retrieve a list of actors by their IDs
    List<Acteur> findActeursByIds(List<Integer> ids);
}
