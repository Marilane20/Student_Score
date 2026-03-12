package com.example.studentScore.service;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.repository.EtudiantRepository;
import com.example.studentScore.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repository;
    private final NoteRepository noteRepository;

    public EtudiantService(EtudiantRepository repository, NoteRepository noteRepository) {
        this.repository = repository;
        this.noteRepository = noteRepository;
    }

    public List<Etudiant> getAll(){
        return repository.findAll();
    }

    public void save(Etudiant e) {
        if (repository.existsById(e.getMatricule())) {
            throw new RuntimeException("Erreur : Le matricule " + e.getMatricule() + " est déjà utilisé !");
        }
        repository.save(e);
    }

    public List<Etudiant> findAll(){

        return repository.findAll();
    }

    public Etudiant findById(String matricule){
        return repository.findById(matricule).orElse(null);

    }

    @Transactional
    public void delete(String matricule){
        noteRepository.deleteByEtudiantMatricule(matricule);
        repository.deleteById(matricule);
    }

    public void update(String matricule, Etudiant etudiant){

        Etudiant e = repository.findById(matricule).orElseThrow();

        e.setNom(etudiant.getNom());
        e.setPrenom(etudiant.getPrenom());

        repository.save(e);
    }

    public Etudiant findByMatricule(String matricule){

        return repository.findById(matricule).orElse(null);
    }


}
