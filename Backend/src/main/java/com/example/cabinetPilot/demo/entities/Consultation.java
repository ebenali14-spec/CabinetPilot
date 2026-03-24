package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idConsultation;
    private LocalDate date;
    private String motif; // brief desc of what the doc is going to do

    @ManyToOne
    @JoinColumn(name = "dossier_id")
    private DossierMedical dossierMedical;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @OneToMany(mappedBy = "consultation",cascade = CascadeType.ALL)
    private List<Note> notes;

    @OneToMany(mappedBy = "consultation",cascade = CascadeType.ALL)
    private List<Diagnostic> diagnostics;

    @OneToMany(mappedBy = "consultation",cascade = CascadeType.ALL)
    private List<Ordonnance> ordonnances;

    @OneToMany(mappedBy = "consultation",cascade = CascadeType.ALL)
    private List<Traitement> traitements;

}
