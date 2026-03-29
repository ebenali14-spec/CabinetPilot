package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.DossierMedicalDTO;
import com.example.cabinetPilot.demo.entities.ModifyDossierDTO;

public interface IDossierService {
    public DossierMedicalDTO getDossierByPatient(int patientId);
    public DossierMedical creerDossier(int patientId, CreateDossierDTO dto);
    public DossierMedical updateInfos(ModifyDossierDTO m , int idDossier);

}
