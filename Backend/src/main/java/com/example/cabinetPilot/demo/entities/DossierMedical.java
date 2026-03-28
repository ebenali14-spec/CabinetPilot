package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class DossierMedical {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDossier;
    private String groupeSanguin;

    @ElementCollection
    private List<String> allergies;

    @ElementCollection
    private List<String> antecedentsMedicaux;

    @ElementCollection
    private List<String> maladiesChroniques;
    private LocalDate dateCreation;

    @OneToOne(mappedBy = "dossierMedical")
    private Patient patient;

    @OneToMany(mappedBy = "dossierMedical",cascade = CascadeType.ALL)
    private List<Consultation> consultations;

    public List<String> getAllergies() {
        return allergies;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }

    public List<String> getAntecedentsMedicaux() {
        return antecedentsMedicaux;
    }

    public void setAntecedentsMedicaux(List<String> antecedentsMedicaux) {
        this.antecedentsMedicaux = antecedentsMedicaux;
    }

    public List<Consultation> getConsultations() {
        return consultations;
    }

    public void setConsultations(List<Consultation> consultations) {
        this.consultations = consultations;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public int getIdDossier() {
        return idDossier;
    }

    public void setIdDossier(int idDossier) {
        this.idDossier = idDossier;
    }

    public List<String> getMaladiesChroniques() {
        return maladiesChroniques;
    }

    public void setMaladiesChroniques(List<String> maladiesChroniques) {
        this.maladiesChroniques = maladiesChroniques;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public DossierMedical(List<String> allergies, List<String> antecedentsMedicaux, LocalDate dateCreation, String groupeSanguin, List<String> maladiesChroniques, Patient patient) {
        this.allergies = allergies;
        this.antecedentsMedicaux = antecedentsMedicaux;
        this.dateCreation = dateCreation;
        this.groupeSanguin = groupeSanguin;
        this.maladiesChroniques = maladiesChroniques;
        this.patient = patient;
    }

    public DossierMedical() {
    }
}
