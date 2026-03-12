package com.example.studentScore.controller;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.model.Matiere;
import com.example.studentScore.model.Note;
import com.example.studentScore.service.EtudiantService;
import com.example.studentScore.service.MatiereService;
import com.example.studentScore.service.NoteService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;
    private final EtudiantService etudiantService;
    private final MatiereService matiereService;

    public NoteController(NoteService noteService,
                          EtudiantService etudiantService,
                          MatiereService matiereService) {
        this.noteService = noteService;
        this.etudiantService = etudiantService;
        this.matiereService = matiereService;
    }

    // Afficher la page des notes
    @GetMapping
    public String afficherNotes(Model model) {

        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("matieres", matiereService.findAll());
        model.addAttribute("notes", noteService.findAll());

        return "notes";
    }


    @PostMapping("/save")
    public String saveNote(@RequestParam String matricule,
                           @RequestParam String code,
                           @RequestParam double valeur,
                           Model model) { // Ajoute Model model ici
        try {
            Etudiant etudiant = etudiantService.findById(matricule);
            Matiere matiere = matiereService.findById(code);

            Note note = new Note();
            note.setEtudiant(etudiant);
            note.setMatiere(matiere);
            note.setValeur(valeur);

            noteService.save(note);
            return "redirect:/notes";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("etudiants", etudiantService.findAll());
            model.addAttribute("matieres", matiereService.findAll());
            model.addAttribute("notes", noteService.findAll());
            return "notes";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){

        Note note = noteService.findById(id);

        model.addAttribute("note", note);

        return "editNote";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestParam double valeur, Model model) {
        try {
            Note note = noteService.findById(id);
            note.setValeur(valeur);
            noteService.save(note);
            return "redirect:/notes";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("note", noteService.findById(id));
            return "editNote";
        }
    }
}