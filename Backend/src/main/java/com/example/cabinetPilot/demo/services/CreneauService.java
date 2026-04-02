package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.dtos.ChangeDispoCreneau;
import com.example.cabinetPilot.demo.dtos.CreneauDTO;
import com.example.cabinetPilot.demo.dtos.CreneauGenerateDTO;
import com.example.cabinetPilot.demo.entities.*;
import com.example.cabinetPilot.demo.repositories.AppointmentRepository;
import com.example.cabinetPilot.demo.repositories.CreneauRepository;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreneauService implements ICreneauService {
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    CreneauRepository creneauRepository;
    @Autowired
    AppointmentRepository appointmentRepository;
    @Override
    public List<CreneauDTO> generateCreneaux(CreneauGenerateDTO dto) {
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
        } return creneauRepository.saveAll(creneaux) .stream()
                .map(c->new CreneauDTO(c,!appointmentRepository.existsByCreneau_Id(c.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public List<CreneauDTO> getAllCreneaux() {
        return creneauRepository.findAll().stream()
                 .map(c->new CreneauDTO(c,!appointmentRepository.existsByCreneau_Id(c.getId())))
                .collect(Collectors.toList());
    }

    @Override
    public void updateDisponibilite(boolean dispo,int id) {
        Creneau creneau = creneauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Créneau non trouvé"));
        creneau.setDisponible(dispo);
        creneauRepository.save(creneau);
    }
}
