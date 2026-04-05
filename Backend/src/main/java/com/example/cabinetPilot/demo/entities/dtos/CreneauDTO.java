package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.Creneau;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreneauDTO {
    private int idDTO;
    private int doctorId;
    private LocalDate jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private int duree;
    private boolean disponible; // a definir par staff
    private boolean nonReserve ; // pour  savoir si on peut le rendre dispo again or not


    public CreneauDTO() {
    }
    public CreneauDTO(Creneau creneau,boolean notreserved ) {
        this.doctorId = creneau.getDoctor().getIdUser();
        this.idDTO=creneau.getId();
        this.jour = creneau.getDateHeure().toLocalDate();
        this.heureDebut = creneau.getDateHeure().toLocalTime();
        this.disponible= creneau.isDisponible();
        this.nonReserve=notreserved;
        this.duree = creneau.getDuree();
        this.heureFin = this.heureDebut.plusMinutes(this.duree);
    }

    public boolean isNonReserve() {
        return nonReserve;
    }

    public void setNonReserve(boolean nonReserve) {
        this.nonReserve = nonReserve;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public LocalDate getJour() {
        return jour;
    }

    public void setJour(LocalDate jour) {
        this.jour = jour;
    }

    public int getIdDTO() {
        return idDTO;
    }

    public void setIdDTO(int idDTO) {
        this.idDTO = idDTO;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
