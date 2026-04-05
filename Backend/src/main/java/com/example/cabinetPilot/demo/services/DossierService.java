package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.ConsultationDTO;
import com.example.cabinetPilot.demo.entities.dtos.DossierMedicalDTO;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.dtos.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.*;
import com.example.cabinetPilot.demo.repositories.AppointmentRepository;
import com.example.cabinetPilot.demo.repositories.DossierMedicalRepository;
import com.example.cabinetPilot.demo.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DossierService implements IDossierService {

    @Autowired
    DossierMedicalRepository dossierRepository;

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    AppointmentRepository appointmentRepository;
    @Override
    public DossierMedicalDTO getDossierByPatient(int patientId) {
        DossierMedical dossier = dossierRepository.findByPatient_IdUser(patientId)
                .orElseThrow(() -> new RuntimeException("Dossier non trouvé"));

        Patient patient = dossier.getPatient();

        List<ConsultationDTO> consultationsDTO = dossier.getConsultations()
                .stream()
                .map(ConsultationDTO::new)
                .collect(Collectors.toList());

        List<AppointmentDTO> appointmentsDTO = appointmentRepository
                .findAllByPatient_IdUser(patientId)
                .stream()
                .map(AppointmentDTO::new)
                .collect(Collectors.toList());

        DossierMedicalDTO dto = new DossierMedicalDTO(dossier,patient);
        dto.setConsultations(consultationsDTO);

        return dto;
    }
    @Override
    public DossierMedical creerDossier(int patientId, CreateDossierDTO dto) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient non trouvé"));

        if (dossierRepository.findByPatient_IdUser(patientId).isPresent())
            throw new RuntimeException("Dossier déjà existant");

        DossierMedical dossier = new DossierMedical();
        dossier.setPatient(patient);
        dossier.setGroupeSanguin(dto.getGroupeSanguin());
        dossier.setAllergies(dto.getAllergies());
        dossier.setAntecedentsMedicaux(dto.getAntecedentsMedicaux());
        dossier.setMaladiesChroniques(dto.getMaladiesChroniques());
        dossier.setDateCreation(LocalDate.now());
        DossierMedical saved = dossierRepository.save(dossier);
        patient.setDossierMedical(saved);
        patientRepository.save(patient);
        return saved;


    }

    @Override
    public DossierMedical updateInfos(CreateDossierDTO m, int idDossier) {
        DossierMedical dossier = dossierRepository.findById(idDossier)
                .orElseThrow(() -> new RuntimeException("Dossier non trouvé"));

        dossier.setGroupeSanguin(m.getGroupeSanguin());
        dossier.setAllergies(m.getAllergies());
        dossier.setAntecedentsMedicaux(m.getAntecedentsMedicaux());
        dossier.setMaladiesChroniques(m.getMaladiesChroniques());

        return dossierRepository.save(dossier);
    }


}
