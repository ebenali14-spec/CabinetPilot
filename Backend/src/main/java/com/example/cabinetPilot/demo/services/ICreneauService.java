package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.ChangeDispoCreneau;
import com.example.cabinetPilot.demo.entities.Creneau;
import com.example.cabinetPilot.demo.entities.CreneauDTO;
import com.example.cabinetPilot.demo.entities.CreneauGenerateDTO;

import java.util.List;

public interface ICreneauService {
    public List<CreneauDTO> generateCreneaux(CreneauGenerateDTO dto);
    public List<CreneauDTO> getAllCreneaux();
    public void updateDisponibilite(ChangeDispoCreneau dto);
}
