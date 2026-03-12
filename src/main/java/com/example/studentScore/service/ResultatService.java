package com.example.studentScore.service;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.model.Note;
import com.example.studentScore.repository.EtudiantRepository;
import com.example.studentScore.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ResultatService {


    NoteRepository noteRepository;
    EtudiantRepository etudiantRepository;

    public ResultatService(NoteRepository noteRepository ,  EtudiantRepository etudiantRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
    }

    public double moyenneEtudiant(Etudiant e){

        List<Note> notes = noteRepository.findByEtudiant(e);

        double somme = 0;
        int coefTotal = 0;

        for(Note n : notes){

            somme += n.getValeur() * n.getMatiere().getCoef();
            coefTotal += n.getMatiere().getCoef();

        }

        if(coefTotal == 0) return 0;

        return somme / coefTotal;
    }

    public Map<Etudiant,Double> classement(){

        List<Etudiant> etudiants = etudiantRepository.findAll();

        Map<Etudiant,Double> resultats = new HashMap<>();

        for(Etudiant e : etudiants){

            resultats.put(e,moyenneEtudiant(e));

        }

        return resultats.entrySet()
                .stream()
                .sorted(Map.Entry.<Etudiant,Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        LinkedHashMap::new
                ));
    }

    public double moyenneClasse(){

        List<Etudiant> etudiants = etudiantRepository.findAll();

        double somme = 0;

        for(Etudiant e : etudiants){

            somme += moyenneEtudiant(e);

        }

        if(etudiants.size()==0) return 0;

        return somme / etudiants.size();
    }

    public Map<Etudiant, Double> admisAvecNotes() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        Map<Etudiant, Double> admisMap = new HashMap<>();

        for (Etudiant e : etudiants) {
            double moy = moyenneEtudiant(e);
            if (moy >= 10) {
                admisMap.put(e, moy);
            }
        }
        // On trie par note décroissante
        return admisMap.entrySet().stream()
                .sorted(Map.Entry.<Etudiant, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }

    public Etudiant premier(){

        Map<Etudiant,Double> classement = classement();

        if(classement.isEmpty()){
            return null;
        }

        return classement.entrySet().iterator().next().getKey();
    }

    public Etudiant dernier(){

        List<Map.Entry<Etudiant,Double>> liste =
                new ArrayList<>(classement().entrySet());

        if(liste.isEmpty()){
            return null;
        }

        return liste.get(liste.size()-1).getKey();
    }

    public Map<Etudiant, Double> auDessusMoyenneAvecNotes() {
        double moyClasse = moyenneClasse();
        List<Etudiant> etudiants = etudiantRepository.findAll();
        Map<Etudiant, Double> result = new HashMap<>();

        for (Etudiant e : etudiants) {
            double moy = moyenneEtudiant(e);
            if (moy >= moyClasse) {
                result.put(e, moy);
            }
        }
        return result;
    }





}



