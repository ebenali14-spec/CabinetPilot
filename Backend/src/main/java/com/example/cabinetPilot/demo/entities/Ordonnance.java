package com.example.cabinetPilot.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "ordonnance")
public class Ordonnance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ElementCollection
    private List<String> medicaments;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;

    public Ordonnance(Consultation consultation, List<String> medicaments) {
        this.consultation = consultation;
        this.medicaments = medicaments;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public Ordonnance() {
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getMedicaments() {
        return medicaments;
    }

    public void setMedicaments(List<String> medicaments) {
        this.medicaments = medicaments;
    }
}
