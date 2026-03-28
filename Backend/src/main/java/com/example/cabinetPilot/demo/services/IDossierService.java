package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.DossierMedicalDTO;

public interface IDossierService {
    DossierMedicalDTO getDossierByPatient(int patientId);
    DossierMedical creerDossier(int patientId, CreateDossierDTO dto);
}
