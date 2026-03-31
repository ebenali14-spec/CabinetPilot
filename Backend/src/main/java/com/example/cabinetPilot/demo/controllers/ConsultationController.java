package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.Consultation;
import com.example.cabinetPilot.demo.entities.CreateConsultationDTO;
import com.example.cabinetPilot.demo.entities.ResDTO;
import com.example.cabinetPilot.demo.services.IConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/consultation")
public class ConsultationController {

    @Autowired
    IConsultationService consultationService;
// creer consultationn
    @PostMapping("")
    public ResponseEntity<ResDTO> creerConsultation(@RequestBody CreateConsultationDTO dto) {
        try {
            Consultation c=consultationService.creerConsultation(dto);
            return ResponseEntity.ok(new ResDTO("Consultation créée avec succès "));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
}
