package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Creneau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CreneauRepository extends JpaRepository<Creneau,Integer> {
    List<Creneau> findByDisponibleTrue();

    List<Creneau> findByDateHeureAfter(LocalDateTime now);
    List<Creneau> findByDateHeureBefore(LocalDateTime now);
}

