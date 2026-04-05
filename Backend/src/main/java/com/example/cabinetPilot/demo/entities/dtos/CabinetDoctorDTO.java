package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.Cabinet;
import com.example.cabinetPilot.demo.entities.Doctor;

public class CabinetDoctorDTO {

    private int idCabinet;
    private String adresse;
    private String telephoneCabinet;
    private String description;


    private int idUser;
    private String nom;
    private String prenom;
    private String email;
    private String login;

    private String telephone;



    private String specialite;
    private String numeroOrdre;


    public CabinetDoctorDTO(Doctor doctor, Cabinet cabinet) {


        if (cabinet != null) {
            this.idCabinet = cabinet.getIdCabinet();
            this.adresse = cabinet.getAdresse();
            this.telephoneCabinet = cabinet.getTelephoneCabinet();
            this.description = cabinet.getDescription();

        }


        if (doctor != null) {

            this.idUser = doctor.getIdUser();
            this.nom = doctor.getNom();
            this.prenom = doctor.getPrenom();
            this.email = doctor.getEmail();
            this.login = doctor.getLogin();
            this.telephone = doctor.getTelephone();

            this.specialite = doctor.getSpecialite();
            this.numeroOrdre = doctor.getNumeroOrdre();
        }
    }

    public int getIdCabinet() {
        return idCabinet;
    }

    public void setIdCabinet(int idCabinet) {
        this.idCabinet = idCabinet;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }





    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getNumeroOrdre() {
        return numeroOrdre;
    }

    public void setNumeroOrdre(String numeroOrdre) {
        this.numeroOrdre = numeroOrdre;
    }

    public String getTelephoneCabinet() {
        return telephoneCabinet;
    }

    public void setTelephoneCabinet(String telephoneCabinet) {
        this.telephoneCabinet = telephoneCabinet;
    }

}
