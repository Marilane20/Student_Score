package com.example.studentScore.controller;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.service.EtudiantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service){
        this.service = service;
    }

    // afficher la page étudiants
    @GetMapping
    public String listeEtudiants(Model model){
        model.addAttribute("etudiants", service.getAll());
        model.addAttribute("etudiant", new Etudiant());
        return "etudiants";
    }

    // ajouter étudiant
    @PostMapping("/save")
    public String saveEtudiant(Etudiant etudiant, Model model) {
        try {
            service.save(etudiant);
            return "redirect:/etudiants";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("etudiants", service.getAll());
            model.addAttribute("etudiant", etudiant);
            return "etudiants";
        }
    }

    // supprimer étudiant
    @GetMapping("/delete/{matricule}")
    public String deleteEtudiant(@PathVariable String matricule){
        service.delete(matricule);
        return "redirect:/etudiants";
    }

    //formulaire de modification d'un etudiant
    @GetMapping("/edit/{matricule}")
    public String edit(@PathVariable String matricule, Model model){

        Etudiant etudiant = service.findByMatricule(matricule);

        model.addAttribute("etudiant", etudiant);

        return "edit";
    }

    //enregistrer modification etudiant
    @PostMapping("/update/{matricule}")
    public String update(@PathVariable String matricule, Etudiant etudiant){

        service.update(matricule, etudiant);

        return "redirect:/etudiants";
    }
}