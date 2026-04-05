package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.CabinetDoctorDTO;
import com.example.cabinetPilot.demo.entities.dtos.StaffDTO;
import com.example.cabinetPilot.demo.entities.*;
import com.example.cabinetPilot.demo.entities.dtos.PatientDTO;
import com.example.cabinetPilot.demo.repositories.CabinetRepository;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import com.example.cabinetPilot.demo.repositories.PatientRepository;
import com.example.cabinetPilot.demo.repositories.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GestionProfilService implements IGestionProfilService {
@Autowired
    StaffRepository staffRepository;
    @Autowired
    PatientRepository patientRepository;
    @Autowired
    DoctorRepository doctorRepository;
@Autowired
    CabinetRepository cabinetRepository;

    @Override
    public Patient gestionProfilPatient(PatientDTO p) {
        Patient patient=patientRepository.findById(p.getId()).orElseThrow(()->new RuntimeException("Patient introuvable"));
        patient.setNom(p.getNom());
        patient.setPrenom(p.getPrenom());
        patient.setEmail(p.getEmail());
        patient.setLogin(p.getLogin());
        patient.setTelephone(p.getTelephone());
        patient.setDateNaissance(p.getDateNaissance());
        patient.setSexe(p.getSexe());
        patient.setAdresse(p.getAdresse());
        return patientRepository.save(patient);

    }

    @Override
    public PatientDTO getPatient(int id) {
        Patient patient=patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient introuvable"));
        return new PatientDTO(patient);

    }

    @Override
    public CabinetDoctorDTO getDoc(int id) {
        Doctor doc=doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Docteur introuvable"));
        return new CabinetDoctorDTO(doc,doc.getCabinet());
    }

    @Override
    public Doctor gestionProfilDoc(CabinetDoctorDTO dto) {
        Doctor doctor = doctorRepository.findById(dto.getIdUser())
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));

        doctor.setNom(dto.getNom());
        doctor.setPrenom(dto.getPrenom());
        doctor.setEmail(dto.getEmail());
        doctor.setTelephone(dto.getTelephone());
        doctor.setSpecialite(dto.getSpecialite());
        doctor.setNumeroOrdre(dto.getNumeroOrdre());

        Cabinet cabinet = cabinetRepository.findByDoctor_IdUser(doctor.getIdUser()).orElse(new Cabinet());
        cabinet.setAdresse(dto.getAdresse());
        cabinet.setTelephoneCabinet(dto.getTelephoneCabinet());
        cabinet.setDescription(dto.getDescription());
        cabinet.setDoctor(doctor);

        cabinetRepository.save(cabinet);
        return doctorRepository.save(doctor);
    }

    @Override
    public StaffDTO getStaff(int idStaff) {
        Staff staff = staffRepository.findById(idStaff)
                .orElseThrow(() -> new RuntimeException("Staff non trouvé"));
        return new StaffDTO(staff);
    }

    @Override
    public StaffDTO updateStaff( StaffDTO dto) {
        Staff staff = staffRepository.findById(dto.getIdUser())
                .orElseThrow(() -> new RuntimeException("Staff non trouvé"));

        staff.setNom(dto.getNom());
        staff.setPrenom(dto.getPrenom());
        staff.setEmail(dto.getEmail());
        staff.setTelephone(dto.getTelephone());
        staff.setPoste(dto.getPoste());
        return new StaffDTO(staffRepository.save(staff));
    }

    @Override
    public CabinetDoctorDTO getInfosHome() {
        Doctor doctor = doctorRepository.findAll().get(0);
        Cabinet cabinet = doctor.getCabinet();
        return new CabinetDoctorDTO(doctor, cabinet);
    }
}
