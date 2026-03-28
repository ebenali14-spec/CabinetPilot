package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.DossierMedical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DossierMedicalRepository extends JpaRepository<DossierMedical, Integer> {
    Optional<DossierMedical> findByPatient_IdUser(int patientId);
}
