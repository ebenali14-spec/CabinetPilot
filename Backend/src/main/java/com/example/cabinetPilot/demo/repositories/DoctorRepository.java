package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.print.Doc;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Integer> {
    int countByStaffsIsNotEmpty();
}
