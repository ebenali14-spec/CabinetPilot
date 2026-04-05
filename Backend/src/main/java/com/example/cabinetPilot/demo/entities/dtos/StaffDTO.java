package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.entities.Staff;

public class StaffDTO {
    private int idUser;
    private String nom;
    private String prenom;
    private String email;
    private String login;
    private String telephone;
    private String poste;
    private String role;

    public StaffDTO() {
    }

    public StaffDTO(Staff staff){
        this.idUser = staff.getIdUser();
        this.nom = staff.getNom();
        this.prenom = staff.getPrenom();
        this.email = staff.getEmail();
        this.login = staff.getLogin();
        this.telephone = staff.getTelephone();
        this.poste = staff.getPoste();
        this.role = staff.getRole().name();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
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

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
