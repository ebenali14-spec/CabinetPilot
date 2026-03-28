package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    private AppointmentStatus statut; // EN_ATTENTE, CONFIRME, ANNULE, EFFECTUE, ABSENT
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name="creneau_id")
    private Creneau creneau;

    public Appointment(Creneau creneau, LocalDateTime date, Doctor doctor, Patient patient, AppointmentStatus statut) {
        this.creneau = creneau;
        this.date = date;
        this.doctor = doctor;
        this.patient = patient;
        this.statut = statut;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    public void setCreneau(Creneau creneau) {
        this.creneau = creneau;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Appointment() {
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public AppointmentStatus getStatut() {
        return statut;
    }

    public void setStatut(AppointmentStatus statut) {
        this.statut = statut;
    }
}
