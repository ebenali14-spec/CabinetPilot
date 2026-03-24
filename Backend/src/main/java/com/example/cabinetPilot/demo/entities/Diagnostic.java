package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

@Entity

public class Diagnostic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String description;
    private String code;
    @ManyToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
