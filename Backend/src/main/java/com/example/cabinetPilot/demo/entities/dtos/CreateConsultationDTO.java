package com.example.cabinetPilot.demo.entities.dtos;

import java.util.List;

public class CreateConsultationDTO {
    private String motif;
    private int appointmentId;      // pour récupérer doctor + dossier automatiquement
    private List<String> notes;     // a mettre dans l entity notes
    private List<DiagnosticDTO> diagnostics;
    private List<OrdonnanceDTO> ordonnances;
    private List<TraitementDTO> traitements;

    public CreateConsultationDTO(int appointmentId, List<DiagnosticDTO> diagnostics, String motif, List<String> notes, List<OrdonnanceDTO> ordonnances, List<TraitementDTO> traitements) {
        this.appointmentId = appointmentId;
        this.diagnostics = diagnostics;
        this.motif = motif;
        this.notes = notes;
        this.ordonnances = ordonnances;
        this.traitements = traitements;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public List<DiagnosticDTO> getDiagnostics() {
        return diagnostics;
    }

    public void setDiagnostics(List<DiagnosticDTO> diagnostics) {
        this.diagnostics = diagnostics;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public List<String> getNotes() {
        return notes;
    }

    public void setNotes(List<String> notes) {
        this.notes = notes;
    }

    public List<OrdonnanceDTO> getOrdonnances() {
        return ordonnances;
    }

    public void setOrdonnances(List<OrdonnanceDTO> ordonnances) {
        this.ordonnances = ordonnances;
    }

    public List<TraitementDTO> getTraitements() {
        return traitements;
    }

    public void setTraitements(List<TraitementDTO> traitements) {
        this.traitements = traitements;
    }
}
