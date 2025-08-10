package com.gestion.filmotheque.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import com.gestion.filmotheque.entities.Categorie;
import com.gestion.filmotheque.entities.Film;
import com.gestion.filmotheque.repository.CategorieRepository;
import com.gestion.filmotheque.repository.FilmRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCategorie implements IServiceCategorie {

    private final CategorieRepository categorieRepository;
    private final FilmRepository filmRepository;

    @Override
    public Categorie createCategorie(Categorie c) {
        return categorieRepository.save(c);
    }

    @Override
    public Categorie findCategorieById(int id) {
        return categorieRepository.findById(id).orElse(null); // Handle the case if category is not found
    }

    @Override
    public List<Categorie> findAllCategories() {
        return categorieRepository.findAll();
    }

    @Override
    public Categorie updateCategorie(Categorie c) {
        return categorieRepository.save(c);
    }

    // Updated deleteCategorie method with @Transactional
    @Override
    @Transactional
    public void deleteCategorie(int id) {
        // Find the category to delete
        Categorie categorieToDelete = categorieRepository.findById(id).orElse(null);

        if (categorieToDelete != null) {
            // Find or create the "Sans Catégorie" category
            Categorie sansCategorie = categorieRepository.findByNom("Sans categorie");

            if (sansCategorie == null) {
                // If "Sans Catégorie" does not exist, create it
                sansCategorie = new Categorie();
                sansCategorie.setNom("Sans Catégorie");
                categorieRepository.save(sansCategorie);
            }

            // Reassign films from the category being deleted to "Sans Catégorie"
            for (Film film : categorieToDelete.getFilms()) {
                film.setCategorie(sansCategorie);
                filmRepository.save(film); // Save updated film
            }

            // After reassignment, delete the category
            categorieRepository.delete(categorieToDelete);
        }
    }

    @Override
    public List<Categorie> findAllByIds(List<Integer> ids) {
        return categorieRepository.findAllById(ids);
    }
}
