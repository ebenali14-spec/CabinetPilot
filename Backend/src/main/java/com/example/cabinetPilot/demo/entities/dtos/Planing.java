package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.enums.AppointmentStatus;

import java.time.LocalDateTime;


public class Planing {
    private LocalDateTime date;
    private String fullName;
    private AppointmentStatus statut;

    public Planing(LocalDateTime date, String fullName, AppointmentStatus statut) {
        this.date = date;
        this.fullName = fullName;
        this.statut = statut;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public AppointmentStatus getStatut() {
        return statut;
    }

    public void setStatut(AppointmentStatus statut) {
        this.statut = statut;
    }
}
