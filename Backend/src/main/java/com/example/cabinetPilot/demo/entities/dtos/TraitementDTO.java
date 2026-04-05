package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.enums.TraitementStatutEnum;

import java.time.LocalDate;

public class TraitementDTO {
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private TraitementStatutEnum statut;

    public TraitementDTO(LocalDate dateDebut, LocalDate dateFin, String description, TraitementStatutEnum statut) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.description = description;
        this.statut = statut;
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

    public TraitementStatutEnum getStatut() {
        return statut;
    }

    public void setStatut(TraitementStatutEnum statut) {
        this.statut = statut;
    }
}
