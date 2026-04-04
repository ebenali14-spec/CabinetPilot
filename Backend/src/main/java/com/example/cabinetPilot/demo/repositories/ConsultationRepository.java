package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
@Repository
public interface ConsultationRepository extends JpaRepository<Consultation,Integer> {
    boolean existsByAppointment_Id(int idApointment);
    int countByDoctor_IdUserAndDate(int idDoctor, LocalDate today);
}
