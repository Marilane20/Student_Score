package com.example.studentScore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Etudiant {

    @Id
    private String matricule;
    private String nom;
    private String prenom;
    private int age;
}
