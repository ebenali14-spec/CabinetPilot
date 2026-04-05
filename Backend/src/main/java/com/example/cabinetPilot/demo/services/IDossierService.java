package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.dtos.DossierMedicalDTO;


public interface IDossierService {
    public DossierMedicalDTO getDossierByPatient(int patientId);
    public DossierMedical creerDossier(int patientId, CreateDossierDTO dto);
    public DossierMedical updateInfos(CreateDossierDTO m , int idDossier);

}
