package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class PatientEntry {
    private String nom;
    private String prenom;
    private String adresse;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateNaissance;
    private String sexe; // On peut aussi utiliser une Enum (HOMME, FEMME)
    private String email;
    private String telephone; // String est préférable pour garder le '0' initial
    private String login;
    private String password;
    private int idDoc;

    public PatientEntry() {
    }

    public PatientEntry(String adresse, LocalDate dateNaissance, String email, int idDoc, String login, String nom, String password, String prenom, String sexe, String telephone) {
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.idDoc = idDoc;
        this.login = login;
        this.nom = nom;
        this.password = password;
        this.prenom = prenom;
        this.sexe = sexe;
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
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

    public int getIdDoc() {
        return idDoc;
    }

    public void setIdDoc(int idDoc) {
        this.idDoc = idDoc;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public Patient createPatient(){
        return new Patient(this.getNom(),this.getPrenom(),this.getEmail(),this.getLogin(),this.getPassword(),this.getTelephone(),
                UserRole.patient,this.getDateNaissance(),this.getSexe(),this.getAdresse());
    }
}
