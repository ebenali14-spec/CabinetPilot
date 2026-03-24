package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class DossierMedical {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDossier;
    private String groupeSanguin;

    @ElementCollection
    private List<String> allergies;

    @ElementCollection
    private List<String> antecedentsMedicaux;

    @ElementCollection
    private List<String> maladiesChroniques;
    private LocalDate dateCreation;

    @OneToOne(mappedBy = "dossierMedical")
    private Patient patient;

    @OneToMany(mappedBy = "dossierMedical",cascade = CascadeType.ALL)
    private List<Consultation> consultations;



}
