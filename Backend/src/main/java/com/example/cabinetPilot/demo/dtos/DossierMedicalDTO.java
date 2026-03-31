package com.example.cabinetPilot.demo.dtos;

import com.example.cabinetPilot.demo.entities.ConsultationDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.Patient;

import java.time.LocalDate;
import java.util.List;

public class DossierMedicalDTO {
    // infos dossier
    private int idDossier;
    private String groupeSanguin;
    private List<String> allergies;
    private List<String> antecedentsMedicaux;
    private List<String> maladiesChroniques;
    private LocalDate dateCreation;

    // infos patient
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresse;
    private LocalDate dateNaissance;
    private String sexe;

    // consultations
    private List<ConsultationDTO> consultations;
    public DossierMedicalDTO(DossierMedical d, Patient p){
        this.idDossier = d.getIdDossier();
        this.groupeSanguin = d.getGroupeSanguin();
        this.allergies = d.getAllergies();
        this.antecedentsMedicaux = d.getAntecedentsMedicaux();
        this.maladiesChroniques = d.getMaladiesChroniques();
        this.dateCreation = d.getDateCreation();

        this.nom = p.getNom();
        this.prenom = p.getPrenom();
        this.email = p.getEmail();
        this.telephone = p.getTelephone();
        this.adresse = p.getAdresse();
        this.dateNaissance = p.getDateNaissance();
        this.sexe = p.getSexe();

    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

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

    public List<ConsultationDTO> getConsultations() {
        return consultations;
    }

    public void setConsultations(List<ConsultationDTO> consultations) {
        this.consultations = consultations;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}