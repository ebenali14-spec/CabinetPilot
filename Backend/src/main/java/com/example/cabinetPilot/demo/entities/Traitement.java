package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.enums.TraitementStatutEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
    @Enumerated(EnumType.STRING)
    private TraitementStatutEnum statut; //EN_COURS, ARRETE, TERMINE

    public Traitement(Consultation consultation, LocalDate dateDebut, LocalDate dateFin, String description, TraitementStatutEnum statut) {
        this.consultation = consultation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.description = description;
        this.statut = statut;
    }

    public Traitement() {
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TraitementStatutEnum getStatut() {
        return statut;
    }

    public void setStatut(TraitementStatutEnum statut) {
        this.statut = statut;
    }

    @ManyToOne
    @JoinColumn(name = "consultation_id")
    @JsonIgnore
    private Consultation consultation;
}
