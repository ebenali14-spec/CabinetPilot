package com.example.cabinetPilot.demo.dtos;

import java.util.List;
import java.util.Map;

public class DoctorDashboardDTO {
    private String nom;
    private String prenom;
    private int totalConsultationsAujourdhui;
    private int totalPatientsAvecRdv;
    int totStaff;
   private List<Planing> planningDuJour;

    public DoctorDashboardDTO(String nom, String prenom,
                              int totalConsultationsAujourdhui,
                              int totalPatientsAvecRdv,
                              List<Planing> planningDuJour,int totStaff) {
        this.nom = nom;
        this.prenom = prenom;
        this.totalConsultationsAujourdhui = totalConsultationsAujourdhui;
        this.totalPatientsAvecRdv = totalPatientsAvecRdv;
        this.planningDuJour = planningDuJour;
        this.totStaff=totStaff;
    }

    public int getTotStaff() {
        return totStaff;
    }

    public void setTotStaff(int totStaff) {
        this.totStaff = totStaff;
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

    public int getTotalConsultationsAujourdhui() {
        return totalConsultationsAujourdhui;
    }

    public void setTotalConsultationsAujourdhui(int totalConsultationsAujourdhui) {
        this.totalConsultationsAujourdhui = totalConsultationsAujourdhui;
    }

    public int getTotalPatientsAvecRdv() {
        return totalPatientsAvecRdv;
    }

    public void setTotalPatientsAvecRdv(int totalPatientsAvecRdv) {
        this.totalPatientsAvecRdv = totalPatientsAvecRdv;
    }

    public List<Planing> getPlanningDuJour() {
        return planningDuJour;
    }

    public void setPlanningDuJour(List<Planing> planningDuJour) {
        this.planningDuJour = planningDuJour;
    }
}
