package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Staff extends User {
    private String poste;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

}
