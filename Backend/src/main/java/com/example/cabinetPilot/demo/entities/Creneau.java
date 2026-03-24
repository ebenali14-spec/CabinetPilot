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
}
