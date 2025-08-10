package com.gestion.filmotheque.controller;

import com.gestion.filmotheque.entities.Categorie;
import com.gestion.filmotheque.service.IServiceCategorie;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.gestion.filmotheque.service.IServiceFilm;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorie/")
@RequiredArgsConstructor
public class CategoryController {

    private final IServiceCategorie iServiceCategorie;
    private final IServiceFilm iServiceFilm;

    // Afficher toutes les catégories
    @GetMapping("all")
    public String listeCategories(Model model) {
        model.addAttribute("categories", iServiceCategorie.findAllCategories());
        return "categorie/affiche";  // Page Thymeleaf "categories.html"
    }

    // Afficher le formulaire d'ajout d'une nouvelle catégorie
    @GetMapping("new")
    public String afficheNewForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        model.addAttribute("films", iServiceFilm.findAllFilms());
        return "categorie/ajout";  // Page "ajoutCategorie.html"
    }

    // Ajouter une catégorie
    @PostMapping("add")
    public String add(@ModelAttribute Categorie categorie) {
        iServiceCategorie.createCategorie(categorie);
        return "redirect:/categorie/all";
    }

    // Supprimer une catégorie
    @RequestMapping(value = "delete/{id}", method = RequestMethod.DELETE)  // Use DELETE method here
    public String delete(@PathVariable int id) {
        iServiceCategorie.deleteCategorie(id);
        return "redirect:/categorie/all";
    }
}

