package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "ordonnance")
public class Ordonnance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDate date;

    @ElementCollection
    private List<String> medicaments;

    @ManyToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
