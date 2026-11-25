package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Etudiant {
    @Id
    private Integer id;

    private String nom;

    private String prenom;

    private String adresse;

    private LocalDate dateNaissance;

    private LocalDate dateModification;

}
