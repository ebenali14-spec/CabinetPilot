package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Doctor extends User {
    private String specialite;
    private String numeroOrdre;

    @OneToOne(mappedBy = "doctor")
    private Cabinet cabinet;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Staff> staffs;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Consultation> consultations;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Patient> patients;
    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getNumeroOrdre() {
        return numeroOrdre;
    }

    public void setNumeroOrdre(String numeroOrdre) {
        this.numeroOrdre = numeroOrdre;
    }

    public Cabinet getCabinet() {
        return cabinet;
    }

    public void setCabinet(Cabinet cabinet) {
        this.cabinet = cabinet;
    }

    public List<Staff> getStaffs() {
        return staffs;
    }

    public void setStaffs(List<Staff> staffs) {
        this.staffs = staffs;
    }

    public List<Consultation> getConsultations() {
        return consultations;
    }

    public void setConsultations(List<Consultation> consultations) {
        this.consultations = consultations;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public Doctor(String specialite, String numeroOrdre, Cabinet cabinet, List<Staff> staffs, List<Consultation> consultations, List<Patient> patients, List<Appointment> appointments) {
        this.specialite = specialite;
        this.numeroOrdre = numeroOrdre;
        this.cabinet = cabinet;
        this.staffs = staffs;
        this.consultations = consultations;
        this.patients = patients;
        this.appointments = appointments;
    }

    public Doctor() {
        super();
    }

    public Doctor(String nom, String prenom, String email, String login, String password, String telephone, UserRole role, String specialite, String numeroOrdre, Cabinet cabinet, List<Staff> staffs, List<Consultation> consultations, List<Patient> patients, List<Appointment> appointments) {
        super(nom, prenom, email, login, password, telephone, role);
        this.specialite = specialite;
        this.numeroOrdre = numeroOrdre;
        this.cabinet = cabinet;
        this.staffs = staffs;
        this.consultations = consultations;
        this.patients = patients;
        this.appointments = appointments;
    }
}
