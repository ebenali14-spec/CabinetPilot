package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.AppointmentCreateDTO;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.*;
import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import com.example.cabinetPilot.demo.repositories.AppointmentRepository;
import com.example.cabinetPilot.demo.repositories.CreneauRepository;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import com.example.cabinetPilot.demo.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService implements IAppointmentService {
    @Autowired
    AppointmentRepository appointmentRepository;
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    PatientRepository patientRepository;
    @Autowired
    CreneauRepository creneauRepository;

    @Override
    public Appointment createAppointment(AppointmentCreateDTO dto) {
        Doctor doctor=doctorRepository.findById(dto.getIdDoctor()).orElseThrow(()->new RuntimeException("Doctor non trouvé"));
        Patient patient=patientRepository.findById(dto.getIdPatient()).orElseThrow(()->new RuntimeException("Patient non trouvé"));
        Creneau creneau=creneauRepository.findById(dto.getIdCreneau()).orElseThrow(()->new RuntimeException("Créneau non trouvé"));
        if(! creneau.isDisponible())
            throw new RuntimeException("Créneau non disponible");
        Appointment appointment=new Appointment(creneau,creneau.getDateHeure(),doctor,patient, AppointmentStatus.CONFIRME);
        creneau.setDisponible(false);
        creneauRepository.save(creneau);
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<AppointmentDTO> getAppointmentsByIdPatient(int id) {
        return appointmentRepository.findAllByPatient_IdUser(id).stream()
                .map(AppointmentDTO::new)
                .toList();


    }

    @Override
    public List<AppointmentDTO> getAllApointments() {
        return appointmentRepository.findAll().stream().map(AppointmentDTO::new).toList();
    }

    @Override
    public Appointment cancelAppointment(int id) {
        Appointment appointment=appointmentRepository.findById(id).orElseThrow(()->new RuntimeException("Votre rendezvous est non trouvé "));
        appointment.setStatut(AppointmentStatus.ANNULE);
        return appointmentRepository.save(appointment);
    }

    @Override
    public boolean deleteAppointment(int id) {
        Appointment appointment=appointmentRepository.findById(id).orElseThrow(()->new RuntimeException( "Rdv non trouvé"));
        if(appointment.getStatut()!=AppointmentStatus.ANNULE)
            throw new RuntimeException("impossible de supprimer un rdv non annulé");
        appointmentRepository.deleteById(id);
        return appointmentRepository.findById(id).isEmpty();
    }
}
