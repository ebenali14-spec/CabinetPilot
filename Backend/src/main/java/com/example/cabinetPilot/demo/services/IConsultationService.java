package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.ConsultationDetailsDTO;
import com.example.cabinetPilot.demo.entities.Consultation;
import com.example.cabinetPilot.demo.entities.dtos.CreateConsultationDTO;

public interface IConsultationService {
    public Consultation creerConsultation(CreateConsultationDTO dto);
    public ConsultationDetailsDTO getConsultationById(int id);
    public Consultation updateConsultation(ConsultationDetailsDTO c);
}
