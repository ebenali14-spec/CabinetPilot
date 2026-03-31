package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.dtos.ChangeDispoCreneau;
import com.example.cabinetPilot.demo.dtos.CreneauDTO;
import com.example.cabinetPilot.demo.dtos.CreneauGenerateDTO;

import java.util.List;

public interface ICreneauService {
    public List<CreneauDTO> generateCreneaux(CreneauGenerateDTO dto);
    public List<CreneauDTO> getAllCreneaux();
    public void updateDisponibilite(boolean dispo,int id);
}
