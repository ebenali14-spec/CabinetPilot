package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.dtos.ConsultationDetailsDTO;
import com.example.cabinetPilot.demo.entities.Consultation;
import com.example.cabinetPilot.demo.entities.dtos.CreateConsultationDTO;
import com.example.cabinetPilot.demo.entities.dtos.ResDTO;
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

    //get consult by Iddd
    @GetMapping("/{id}")
    public ResponseEntity<?> getConsultById(@PathVariable("id") int id){
        try{
            ConsultationDetailsDTO c=consultationService.getConsultationById(id);
            return ResponseEntity.ok(c);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
    // update consult
    @PutMapping()
    public ResponseEntity<ResDTO> updateConsult(@RequestBody ConsultationDetailsDTO c){
        try{
            Consultation consultation=consultationService.updateConsultation(c);
            return ResponseEntity.ok(new ResDTO("Consultation mise a jour avec success"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
}
