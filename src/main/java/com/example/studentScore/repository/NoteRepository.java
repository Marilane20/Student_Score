package com.example.studentScore.repository;

import com.example.studentScore.model.Etudiant;
import com.example.studentScore.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note,Long> {

    List<Note> findByEtudiant(Etudiant etudiant);
    void deleteByEtudiantMatricule(String matricule);
    void deleteByMatiereCode(String code);

}
