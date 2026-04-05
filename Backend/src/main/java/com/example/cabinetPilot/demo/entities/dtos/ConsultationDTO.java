package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.Consultation;

import java.time.LocalDate;

public class ConsultationDTO {
    private int id;
    private LocalDate date;
    private String motif;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
    public ConsultationDTO(Consultation c){
        this.id=c.getIdConsultation();
        this.date=c.getDate();
        this.motif=c.getMotif();
    }
}

