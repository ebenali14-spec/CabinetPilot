package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Doctor,Integer> {
}
