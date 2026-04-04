package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.dtos.CabinetDoctorDTO;
import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.dtos.PatientDTO;
import com.example.cabinetPilot.demo.dtos.StaffDTO;

public interface IGestionProfilService {
    public Patient gestionProfilPatient(PatientDTO p);
    public PatientDTO getPatient(int id);
    public Doctor gestionProfilDoc(CabinetDoctorDTO c);
    public CabinetDoctorDTO getDoc(int id);
    StaffDTO getStaff(int idStaff);
    StaffDTO updateStaff(StaffDTO dto);
    CabinetDoctorDTO getInfosHome();
}
