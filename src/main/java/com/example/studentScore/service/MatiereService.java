package com.example.studentScore.service;

import com.example.studentScore.model.Matiere;
import com.example.studentScore.repository.MatiereRepository;
import com.example.studentScore.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatiereService {

    MatiereRepository repository;
    NoteRepository noteRepository;

    public MatiereService(MatiereRepository repository, NoteRepository noteRepository) {
        this.repository = repository;
        this.noteRepository = noteRepository;
    }

    public List<Matiere> getAll(){

        return repository.findAll();
    }

    public void save(Matiere m) {
        if (repository.existsById(m.getCode())) {
            throw new RuntimeException("Erreur : Le code " + m.getCode() + " existe déjà !");
        }
        repository.save(m);
    }

    public List<Matiere> findAll(){
        return repository.findAll();
    }

    public Matiere findById(String code){
        return repository.findById(code).orElse(null);
    }

    @Transactional
    public void delete(String code){
        noteRepository.deleteByMatiereCode(code);
        repository.deleteById(code);
    }

    public void update(Matiere matiere) {
        repository.save(matiere);
    }

}