package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.enums.UserRole;

import java.time.LocalDate;

public class PatientDTO {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String login;
    private String telephone;
    private LocalDate dateNaissance;
    private String sexe;
    private String adresse;
    private boolean hasDossier;

    public boolean isHasDossier() {
        return hasDossier;
    }

    public void setHasDossier(boolean hasDossier) {
        this.hasDossier = hasDossier;
    }

    // Constructeur vide (nécessaire pour la désérialisation JSON)
    public PatientDTO() {
    }

    // Constructeur complet avec tous les champs (sans password)
    public PatientDTO(int id, String nom, String prenom, String email, String login,
                      String telephone, LocalDate dateNaissance,
                      String sexe, String adresse,boolean hasDossier) {
        this.id = id;
        this.hasDossier=hasDossier;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.login = login;
        this.telephone = telephone;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.adresse = adresse;
    }

    // Constructeur pratique pour transformer un Patient en PatientDTO
    public PatientDTO(Patient patient) {
        this.id = patient.getIdUser(); // Assurez-vous que getId() dans User renvoie un int
        this.nom = patient.getNom();
        this.prenom = patient.getPrenom();
        this.email = patient.getEmail();
        this.login = patient.getLogin();
        this.telephone = patient.getTelephone();

        this.dateNaissance = patient.getDateNaissance();
        this.sexe = patient.getSexe();
        this.adresse = patient.getAdresse();
        this.hasDossier=patient.getDossierMedical()!=null;
    }

    // --- Getters et Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }


    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getSexe() { return sexe; }
    public void setSexe(String sexe) { this.sexe = sexe; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}
