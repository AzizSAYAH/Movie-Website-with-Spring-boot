package com.gestion.filmotheque.service;

import java.util.List;
import com.gestion.filmotheque.entities.Categorie;

public interface IServiceCategorie {
    Categorie createCategorie(Categorie c);
    Categorie findCategorieById(int id);
    List<Categorie> findAllCategories();
    Categorie updateCategorie(Categorie c);
    void deleteCategorie(int id);
    List<Categorie> findAllByIds(List<Integer> ids);
}
