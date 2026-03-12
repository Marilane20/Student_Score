package com.example.studentScore.controller;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.service.ResultatService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/resultats")
public class ResultatController {

    private final ResultatService service;

    public ResultatController(ResultatService service){
        this.service = service;
    }


    @GetMapping("/classement")
    public String classement(Model model){

        model.addAttribute("classement", service.classement());

        return "classement";
    }



    @GetMapping("/admis")
    public String afficherAdmis(Model model) {
        // On appelle la nouvelle méthode
        model.addAttribute("admisMap", service.admisAvecNotes());
        return "admis";
    }

    @GetMapping("/statistiques")
    public String statistiques(Model model) {
        model.addAttribute("premier", service.premier());
        model.addAttribute("dernier", service.dernier());
        model.addAttribute("moyennePremier", service.moyenneEtudiant(service.premier()));
        model.addAttribute("moyenneDernier", service.moyenneEtudiant(service.dernier()));
        model.addAttribute("moyenneClasse", service.moyenneClasse());
        model.addAttribute("auDessusMap", service.auDessusMoyenneAvecNotes());

        return "statistiques";
    }

}