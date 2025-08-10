package com.gestion.filmotheque.service;

import java.util.List;
import com.gestion.filmotheque.entities.Film;
import org.springframework.data.domain.Page;

public interface IServiceFilm {
    Film createFilm(Film f);
    Film findFilmById(int id);
    List<Film> findAllFilms();
    Film updateFilm(Film f);
    void deleteFilm(int id);
    List<Film> findAllByIds(List<Integer> ids);
    List<Film> findFilmsByCategorie(int categorieId);
    List<Film> searchFilmsByTitre(String titre);
    Film findFilmByTitre(String titre); // Add the method to find a film by title
    Page<Film> findPaginetedFilms(int pageNum, int pageSize, String sortField, String sortDir);

}