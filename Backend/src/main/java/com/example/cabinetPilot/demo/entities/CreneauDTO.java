package com.example.cabinetPilot.demo.entities;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreneauDTO {
    private int doctorId;
    private LocalDate jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private int duree;   // durée consultation en minutes
    private int pause;

    public CreneauDTO() {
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

    public int getPause() {
        return pause;
    }

    public void setPause(int pause) {
        this.pause = pause;
    }

    public CreneauDTO(int doctorId, int duree, LocalTime heureDebut, LocalTime heureFin, LocalDate jour, int pause) {
        this.doctorId = doctorId;
        this.duree = duree;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.jour = jour;
        this.pause = pause;
    }
}
