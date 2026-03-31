package com.example.cabinetPilot.demo.entities;

import com.example.cabinetPilot.demo.repositories.CreneauRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
@Component
public class CreneauSceduler {
    @Autowired
    CreneauRepository creneauRepository;

    @Scheduled( fixedRate = 3600000,initialDelay = 0) // every hourrr Effective immediately
    public void desactiverCreneauxExpires() {
        List<Creneau> expires = creneauRepository
                .findByDateHeureBefore(LocalDateTime.now());

        for (Creneau c : expires) {
            if (c.isDisponible()) {
                c.setDisponible(false);
                creneauRepository.save(c);
            }
        }
    }
}
