package com.gestion.filmotheque.controller;

// your imports
import com.gestion.filmotheque.entities.Acteur;
import com.gestion.filmotheque.entities.Categorie;
import com.gestion.filmotheque.entities.Film;
import com.gestion.filmotheque.service.IServiceActeur;
import com.gestion.filmotheque.service.IServiceCategorie;
import com.gestion.filmotheque.service.IServiceFilm;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page; // NEW IMPORT
import org.springframework.data.domain.PageRequest; // just in case
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
@RequestMapping("/film/")
@RequiredArgsConstructor
public class FilmController {

    private final IServiceFilm iServiceFilm;
    private final IServiceCategorie iServiceCategorie;
    private final IServiceActeur iServiceActeur;
    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    // --- Your existing code ---

    @GetMapping("all")
    public String listeFilms(Model model) {
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        return findPaginated(1, "titre", "asc", model);
    }

    // --- New Pagination Method ---y
    @GetMapping("page/{pageNum}")
    public String findPaginated(@PathVariable int pageNum,
                                @RequestParam("sortField") String sortField,
                                @RequestParam("sortDir") String sortDir,
                                Model model) {
        int pageSize = 4;
        Page<Film> page = iServiceFilm.findPaginetedFilms(pageNum, pageSize, sortField, sortDir);

        model.addAttribute("films", page.getContent());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("currentPage", pageNum);

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("selectedCategoryId", 0); // ou la valeur que tu veux par défaut

        return "affiche";
    }

    // --- Your existing code continues below ---

    @GetMapping("new")
    public String afficheNewForm(Model model) {
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        model.addAttribute("film", new Film());
        return "ajout";
    }

    @PostMapping("add")
    public String addFilm(@ModelAttribute Film film, @RequestParam List<Integer> acteurs,
                          @RequestParam("file") MultipartFile file, Model model) {
        return saveFilm(film, acteurs, file, model, "ajout", true);
    }

    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    public String updateFilm(@ModelAttribute Film film, @RequestParam List<Integer> acteurs,
                             @RequestParam(value = "file", required = false) MultipartFile file, Model model) {
        return saveFilm(film, acteurs, file, model, "update", false);
    }

    private String saveFilm(Film film, List<Integer> acteurs, MultipartFile file, Model model, String view, boolean isNew) {
        try {
            if (file != null && !file.isEmpty()) {
                Files.createDirectories(Paths.get(UPLOAD_DIR));
                Path filePath = Paths.get(UPLOAD_DIR).resolve(file.getOriginalFilename());
                Files.write(filePath, file.getBytes());
                film.setPhoto(file.getOriginalFilename());
            } else if (!isNew) {
                film.setPhoto(iServiceFilm.findFilmById(film.getId()).getPhoto());
            }
            film.setActeurs(iServiceActeur.findActeursByIds(acteurs));
            if (isNew) iServiceFilm.createFilm(film); else iServiceFilm.updateFilm(film);
        } catch (IOException | DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Erreur lors du traitement du film.");
            model.addAttribute("categories", iServiceCategorie.findAllCategories());
            model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
            model.addAttribute("film", film);
            return view;
        }
        return "redirect:/film/all";
    }

    @GetMapping("edit/{id}")
    public String afficheEditForm(@PathVariable int id, Model model) {
        return loadFilmForm(id, model, "update");
    }

    @GetMapping("details/{id}")
    public String getFilmDetails(@PathVariable int id, Model model) {
        return loadFilmForm(id, model, "details");
    }

    private String loadFilmForm(int id, Model model, String view) {
        Film film = iServiceFilm.findFilmById(id);
        if (film == null) return "redirect:/film/all";
        model.addAttribute("film", film);
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        return view;
    }

    @DeleteMapping("delete/{id}")
    public String deleteFilm(@PathVariable int id) {
        iServiceFilm.deleteFilm(id);
        return "redirect:/film/all";
    }

    @GetMapping("search")
    public String searchFilms(@RequestParam String titre, Model model) {
        model.addAttribute("films", iServiceFilm.searchFilmsByTitre(titre));
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        return "affiche";
    }
}
