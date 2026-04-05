package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.*;

import java.time.LocalDate;
import java.util.List;

public class ConsultationDetailsDTO {
    private int idConsultation;
    private LocalDate date;
    private String motif;

 ;

    private List<Note> notes;
    private List<Diagnostic> diagnostics;
    private List<Ordonnance> ordonnances;
    private List<Traitement> traitements;


    public ConsultationDetailsDTO() {
    }


    public ConsultationDetailsDTO(Consultation c) {
        this.idConsultation = c.getIdConsultation();
        this.date = c.getDate();
        this.motif = c.getMotif();
        this.notes = c.getNotes();
        this.diagnostics = c.getDiagnostics();
        this.ordonnances = c.getOrdonnances();
        this.traitements = c.getTraitements();
    }


    public int getIdConsultation() {
        return idConsultation;
    }

    public void setIdConsultation(int idConsultation) {
        this.idConsultation = idConsultation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }










    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public List<Diagnostic> getDiagnostics() {
        return diagnostics;
    }

    public void setDiagnostics(List<Diagnostic> diagnostics) {
        this.diagnostics = diagnostics;
    }

    public List<Ordonnance> getOrdonnances() {
        return ordonnances;
    }

    public void setOrdonnances(List<Ordonnance> ordonnances) {
        this.ordonnances = ordonnances;
    }

    public List<Traitement> getTraitements() {
        return traitements;
    }

    public void setTraitements(List<Traitement> traitements) {
        this.traitements = traitements;
    }

}
