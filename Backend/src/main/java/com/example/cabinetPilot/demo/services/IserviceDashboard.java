package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.dtos.DoctorDashboardDTO;
import com.example.cabinetPilot.demo.dtos.PatientDashboardDTO;

public interface IserviceDashboard {
    public PatientDashboardDTO getPatientDashboard(int idPatient);
    public int getdocId();
    DoctorDashboardDTO getDoctorDashboard(int idDoctor);
    DoctorDashboardDTO getStaffDashboard(int idStaff);
}
