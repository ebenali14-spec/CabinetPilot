package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {
    int countByPatient_IdUserAndStatut(int idPatient, AppointmentStatus statut);
   Optional<Appointment> findFirstByPatient_IdUserAndDateAfterOrderByDateAsc(int patientId, LocalDateTime now);
}
