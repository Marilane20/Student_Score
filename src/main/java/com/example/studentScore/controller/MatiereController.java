package com.example.studentScore.controller;

import com.example.studentScore.model.Matiere;
import com.example.studentScore.service.MatiereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matieres")
public class MatiereController {

    MatiereService service;

    public MatiereController(MatiereService service) {
        this.service = service;
    }

    @GetMapping
    public String page(Model model){
        model.addAttribute("matieres", service.getAll());
        model.addAttribute("matiere", new Matiere());
        return "matieres";
    }

    @PostMapping("/save")
    public String save(Matiere m, Model model) {
        try {
            service.save(m);
            return "redirect:/matieres";
        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("matieres", service.getAll());
            model.addAttribute("matiere", m);
            return "matieres";
        }
    }

    @GetMapping("/delete/{code}")
    public String delete(@PathVariable String code){

        service.delete(code);

        return "redirect:/matieres";
    }


    @GetMapping("/edit/{code}")
    public String edit(@PathVariable String code, Model model){
        Matiere m = service.findById(code);
        model.addAttribute("matiere", m);
        return "editMatiere";
    }

    @PostMapping("/update/{code}")
    public String updateMatiere(@PathVariable("code") String code, Matiere matiere) {

        matiere.setCode(code);
        service.update(matiere);

        return "redirect:/matieres";
    }
}