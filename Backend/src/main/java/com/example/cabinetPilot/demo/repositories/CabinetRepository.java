package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Cabinet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CabinetRepository extends JpaRepository<Cabinet,Integer> {
    Optional<Cabinet> findByDoctor_IdUser(int idDoctor);
}
