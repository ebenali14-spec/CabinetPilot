package com.example.cabinetPilot.demo.entities;

import java.time.LocalDateTime;

public class AppointmentDTO {
    private int id;
    private LocalDateTime date;
    private String statut;
    private String nomDoctor;
    private String prenomDoctor;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }



    public String getNomDoctor() {
        return nomDoctor;
    }

    public void setNomDoctor(String nomDoctor) {
        this.nomDoctor = nomDoctor;
    }

    public String getPrenomDoctor() {
        return prenomDoctor;
    }

    public void setPrenomDoctor(String prenomDoctor) {
        this.prenomDoctor = prenomDoctor;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public AppointmentDTO(Appointment a) {
        this.date = a.getDate();
        this.id=a.getId();
        this.statut = a.getStatut().name();
        this.nomDoctor = a.getDoctor().getNom();
        this.prenomDoctor = a.getDoctor().getPrenom();
    }

    public AppointmentDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
