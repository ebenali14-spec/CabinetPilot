package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Creneau;
import com.example.cabinetPilot.demo.entities.CreneauGenerateDTO;

import java.util.List;

public interface ICreneauService {
    List<Creneau> generateCreneaux(CreneauGenerateDTO dto);
}
