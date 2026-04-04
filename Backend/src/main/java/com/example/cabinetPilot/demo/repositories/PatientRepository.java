package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Integer> {
    int countByAppointmentsIsNotEmpty();
}
