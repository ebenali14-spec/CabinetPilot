package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Traitement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut; // EN_COURS, ARRETE, TERMINE

    @ManyToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
