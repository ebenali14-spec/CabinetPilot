package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.*;

import java.util.List;
@Entity
public class Cabinet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCabinet;
    private String adresse;
    private String telephoneCabinet;
    private String description;


    @OneToOne()
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public Cabinet(int idCabinet, String adresse, String telephone, String description, Doctor doctor) {
        this.idCabinet = idCabinet;
        this.adresse = adresse;
        this.telephoneCabinet = telephone;
        this.description = description;
        this.doctor = doctor;
    }

    public Cabinet() {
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

    public String getTelephoneCabinet() {
        return telephoneCabinet;
    }

    public void setTelephoneCabinet(String telephoneCabinet) {
        this.telephoneCabinet = telephoneCabinet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }



    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
}
