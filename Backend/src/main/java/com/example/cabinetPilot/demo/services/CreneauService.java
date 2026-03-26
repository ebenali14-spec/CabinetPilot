package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Creneau;
import com.example.cabinetPilot.demo.entities.CreneauGenerateDTO;
import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.repositories.CreneauRepository;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CreneauService implements ICreneauService {
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    CreneauRepository creneauRepository;
    @Override
    public List<Creneau> generateCreneaux(CreneauGenerateDTO dto) {
        Doctor doctor=doctorRepository.findById(dto.getDoctorId()).orElseThrow(()->new RuntimeException("Médecin non trouvé"));
        List<Creneau> creneaux=new ArrayList<>();
        LocalDateTime current = LocalDateTime.of(dto.getJour(), dto.getHeureDebut());
        LocalDateTime fin = LocalDateTime.of(dto.getJour(), dto.getHeureFin());
        while (current.plusMinutes(dto.getDuree()).isBefore(fin)||
        current.plusMinutes(dto.getDuree()).isEqual(fin)){
            Creneau c=new Creneau();
            c.setDateHeure(current);
            c.setDuree(dto.getDuree());
            c.setDisponible(true);
            c.setDoctor(doctor);
            creneaux.add(c);
            current=current.plusMinutes(dto.getDuree()+dto.getPause());
        } return creneauRepository.saveAll(creneaux);
    }
}
