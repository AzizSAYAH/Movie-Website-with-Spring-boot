package com.gestion.filmotheque.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.gestion.filmotheque.entities.Film;
import com.gestion.filmotheque.repository.FilmRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
@RequiredArgsConstructor
public class ServiceFilm implements IServiceFilm {

    private final FilmRepository filmRepository;

    @Override
    public Film createFilm(Film f) {
        return filmRepository.save(f);
    }

    @Override
    public Film findFilmById(int id) {
        return filmRepository.findById(id).orElse(null); // Handle the case if film is not found
    }

    @Override
    public List<Film> findAllFilms() {
        return filmRepository.findAll();
    }

    @Override
    public Film updateFilm(Film f) {
        return filmRepository.save(f);
    }

    @Override
    public void deleteFilm(int id) {
        filmRepository.deleteById(id);
    }

    @Override
    public List<Film> findAllByIds(List<Integer> ids) {
        return filmRepository.findAllById(ids);
    }

    // Corrected to match the method name in the interface
    @Override
    public List<Film> searchFilmsByTitre(String titre) {
        return filmRepository.findByTitreContaining(titre); // Correct query method in the repository
    }

    @Override
    public Film findFilmByTitre(String titre) {
        return filmRepository.findByTitre(titre); // Query repository for a film with the exact title
    }

    @Override
    public List<Film> findFilmsByCategorie(int categorieId) {
        if (categorieId == 0) {
            return filmRepository.findAll(); // Si l'ID de catégorie est 0, renvoie tous les films
        } else {
            return filmRepository.findByCategorieId(categorieId); // Sinon, filtrer par catégorie
        }
    }
    @Override
    public Page<Film> findPaginetedFilms(int pageNum, int pageSize, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, sort);
        return filmRepository.findAll(pageable);
    }


}
