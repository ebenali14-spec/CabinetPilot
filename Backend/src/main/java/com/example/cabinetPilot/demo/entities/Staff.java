package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.enums.UserRole;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Staff extends User {
    private String poste;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public Staff(Doctor doctor, String poste) {
        this.doctor = doctor;
        this.poste = poste;
    }

    public Staff(String nom, String prenom, String email, String login, String password, String telephone, UserRole role, Doctor doctor, String poste) {
        super(nom, prenom, email, login, password, telephone, role);
        this.doctor = doctor;
        this.poste = poste;
    }

    public Staff() {
        super();
    }
}
