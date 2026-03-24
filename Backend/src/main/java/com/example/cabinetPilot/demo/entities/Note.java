package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String contenu;
    private LocalDateTime date;
    @ManyToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
