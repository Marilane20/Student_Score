package com.example.studentScore.service;

import com.example.studentScore.model.Note;
import com.example.studentScore.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }


    public void validerNote(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new RuntimeException("La note doit être comprise entre 0 et 20 !");
        }
    }

    public void save(Note n) {
        validerNote(n.getValeur());
        repository.save(n);
    }

    public List<Note> findAll(){
        return repository.findAll();
    }

    public Note findById(Long id){
        return repository.findById(id).orElse(null);
    }

}
