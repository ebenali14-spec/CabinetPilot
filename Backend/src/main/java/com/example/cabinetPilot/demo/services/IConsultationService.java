package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Consultation;
import com.example.cabinetPilot.demo.entities.ConsultationDTO;
import com.example.cabinetPilot.demo.entities.CreateConsultationDTO;

public interface IConsultationService {
    public ConsultationDTO creerConsultation(CreateConsultationDTO dto);
}
