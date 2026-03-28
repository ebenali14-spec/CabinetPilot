package com.example.cabinetPilot.demo.services;
import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.entities.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.PatientDashboardDTO;
import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import com.example.cabinetPilot.demo.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ServiceDashboard implements IserviceDashboard {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PatientRepository patientRepository;
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    ConsultationRepository consultationRepository;
    @Autowired
    AppointmentRepository appointmentRepository;

    @Override
    public PatientDashboardDTO getPatientDashboard(int idPatient) {
        Patient patient=patientRepository.findById(idPatient).orElseThrow(()->new RuntimeException("Patient non trouvé"));
        int totAppointments=appointmentRepository.countByPatient_IdUserAndStatut(idPatient, AppointmentStatus.EFFECTUE);
        Appointment appointment=appointmentRepository.findFirstByPatient_IdUserAndDateAfterOrderByDateAsc(idPatient,LocalDateTime.now()).orElse(null);
        AppointmentDTO prochainRdv = appointment == null ? null : new AppointmentDTO(appointment);

        return new PatientDashboardDTO(patient.getNom(), totAppointments, patient.getPrenom(), prochainRdv);

    }

    @Override
    public int getdocId() {
        return doctorRepository.findAll().get(0).getIdUser();
    }
}
