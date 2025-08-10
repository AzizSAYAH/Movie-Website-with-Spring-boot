package com.gestion.filmotheque.controller;

import com.gestion.filmotheque.entities.Film;
import com.gestion.filmotheque.service.IServiceActeur;
import com.gestion.filmotheque.entities.Acteur;
import com.gestion.filmotheque.service.IServiceFilm;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/acteur/")
@RequiredArgsConstructor
public class ActeurController {

    private final IServiceActeur iServiceActeur;
    private final IServiceFilm iServiceFilm;

    // Display the list of acteurs
    @GetMapping("all")
    public String listeActeurs(Model model) {
        model.addAttribute("acteurs", iServiceActeur.findAllActeurs());
        return "acteur/affiche"; // Return the view for the acteur list
    }

    // Display the form to add a new acteur
    // Afficher le formulaire d'ajout d'acteur avec les films disponibles
    @GetMapping("new")
    public String afficheNewForm(Model model) {
        model.addAttribute("acteur", new Acteur());
        model.addAttribute("films", iServiceFilm.findAllFilms()); // Charger les films
        return "acteur/ajout";
    }

    // Ajouter un acteur avec des films associés
    @PostMapping("add")
    public String addActeur(@ModelAttribute Acteur acteur, @RequestParam List<Integer> films) {
        List<Film> filmsAssocies = iServiceFilm.findAllByIds(films);
        acteur.setFilms(filmsAssocies);
        // Ensure each film also knows about the actor
        for (Film film : filmsAssocies) {
            if (film.getActeurs() == null) {
                film.setActeurs(new ArrayList<>());
            }
            film.getActeurs().add(acteur);
        }
        iServiceActeur.createActeur(acteur);
        return "redirect:/acteur/all";
    }


}
