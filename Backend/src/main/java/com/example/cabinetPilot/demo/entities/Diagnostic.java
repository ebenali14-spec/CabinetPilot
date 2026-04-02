package com.example.cabinetPilot.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity

public class Diagnostic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String description;
    private String code;
    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;

    public Diagnostic(String code, Consultation consultation, String description) {
        this.code = code;
        this.consultation = consultation;
        this.description = description;

    }

    public Diagnostic() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
