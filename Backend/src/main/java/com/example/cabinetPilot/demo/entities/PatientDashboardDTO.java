package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.dtos.AppointmentDTO;

public class PatientDashboardDTO {
    private String nom;
    private String prenom;
    private int nombreConsultations;
    private AppointmentDTO prochainRdv;
    public PatientDashboardDTO(String nom, int nombreConsultations, String prenom, AppointmentDTO prochainRdv) {
        this.nom = nom;
        this.nombreConsultations = nombreConsultations;
        this.prenom = prenom;
        this.prochainRdv = prochainRdv;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNombreConsultations() {
        return nombreConsultations;
    }

    public void setNombreConsultations(int nombreConsultations) {
        this.nombreConsultations = nombreConsultations;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public AppointmentDTO getProchainRdv() {
        return prochainRdv;
    }

    public void setProchainRdv(AppointmentDTO prochainRdv) {
        this.prochainRdv = prochainRdv;
    }
}
