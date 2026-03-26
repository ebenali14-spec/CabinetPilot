package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Creneau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime dateHeure;
    private int duree;
    private boolean disponible;

    @ManyToOne
    @JoinColumn(name="doctor_id")
    private Doctor doctor;

    public Creneau(LocalDateTime dateHeure, boolean disponible, Doctor doctor, int duree, int id) {
        this.dateHeure = dateHeure;
        this.disponible = disponible;
        this.doctor = doctor;
        this.duree = duree;
        this.id = id;
    }

    public Creneau() {
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
