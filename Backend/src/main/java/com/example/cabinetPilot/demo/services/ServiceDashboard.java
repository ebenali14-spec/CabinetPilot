package com.example.cabinetPilot.demo.services;
import com.example.cabinetPilot.demo.entities.dtos.DoctorDashboardDTO;
import com.example.cabinetPilot.demo.entities.dtos.Planing;
import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.dtos.PatientDashboardDTO;
import com.example.cabinetPilot.demo.entities.Staff;
import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import com.example.cabinetPilot.demo.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Autowired
    StaffRepository staffRepository;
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

    @Override
    public DoctorDashboardDTO getDoctorDashboard(int idDoctor) {
        Doctor doctor = doctorRepository.findById(idDoctor)
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));
        LocalDate today = LocalDate.now();
        LocalDateTime debutJour = today.atStartOfDay();
        LocalDateTime finJour = today.atTime(23, 59, 59);
        int totalConsultations = consultationRepository.countByDoctor_IdUserAndDate(idDoctor, today);
        int totPatients=patientRepository.countByAppointmentsIsNotEmpty();
        int totStaff=doctorRepository.countByStaffsIsNotEmpty();
        List<Appointment> rdvsToday=appointmentRepository.findByDateBetween(debutJour,finJour);
        List<Planing> planning=rdvsToday.stream()
                .map(rdv->new Planing(rdv.getDate(),rdv.getPatient().getNom()+" "+rdv.getPatient().getPrenom(),rdv.getStatut()))
                .toList();
        return new DoctorDashboardDTO(doctor.getNom(),
                doctor.getPrenom(),totalConsultations,totPatients,planning,totStaff);
    }

    @Override
    public DoctorDashboardDTO getStaffDashboard(int idStaff) {
        Staff staff = staffRepository.findById(idStaff)
                .orElseThrow(() -> new RuntimeException("Staff non trouvé"));
        LocalDate today = LocalDate.now();
        LocalDateTime debutJour = today.atStartOfDay();
        LocalDateTime finJour = today.atTime(23, 59, 59);
        int totalConsultations = consultationRepository.countByDoctor_IdUserAndDate(staff.getDoctor().getIdUser(), today);
        List<Appointment> rdvsToday=appointmentRepository.findByDateBetween(debutJour,finJour);
        List<Planing> planning=rdvsToday.stream()
                .map(rdv->new Planing(rdv.getDate(),rdv.getPatient().getNom()+" "+rdv.getPatient().getPrenom(),rdv.getStatut()))
                .toList();
        return new DoctorDashboardDTO(staff.getNom(),
                staff.getPrenom(),totalConsultations,0,planning,0);

    }
}
