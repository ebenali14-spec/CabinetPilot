package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation,Integer> {
    boolean existsByAppointment_Id(int idApointment);
}
