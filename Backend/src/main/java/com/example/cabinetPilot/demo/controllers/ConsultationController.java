package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.CreateConsultationDTO;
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

    @PostMapping("/creer")
    public ResponseEntity<?> creerConsultation(@RequestBody CreateConsultationDTO dto) {
        try {
            return ResponseEntity.status(201)
                    .body(consultationService.creerConsultation(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
