package com.example.cabinetPilot.demo.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;
@Entity
public class Cabinet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCabinet;
    private String nom;
    private String adresse;
    private String telephone;
    private String description;
    private String photoProfil;

    @ElementCollection
    private List<String> photosCabinet;

    @OneToOne()
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;


}
