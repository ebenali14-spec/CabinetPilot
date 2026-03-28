package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.PatientDashboardDTO;

public interface IserviceDashboard {
    public PatientDashboardDTO getPatientDashboard(int idPatient);
    public int getdocId();
}
