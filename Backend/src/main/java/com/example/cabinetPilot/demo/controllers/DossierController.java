package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.ResDTO;
import com.example.cabinetPilot.demo.services.IDossierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/dossier")
public class DossierController {
        @Autowired
        IDossierService dossierService;

        @GetMapping("/patient/{patientId}")
        public ResponseEntity<?> getDossier(@PathVariable int patientId) {
            try {
                return ResponseEntity.ok(dossierService.getDossierByPatient(patientId));
            } catch (RuntimeException e) {
                return ResponseEntity.status(404).body(e.getMessage());
            }
        }

        @PostMapping("/creer/{patientId}")
        public ResponseEntity<?> creerDossier(
                @PathVariable int patientId,
                @RequestBody CreateDossierDTO dto) {
            try {
                DossierMedical saved = dossierService.creerDossier(patientId, dto);
                return ResponseEntity.status(201).body(new ResDTO("Dossier crééé avec succes"));
            } catch (RuntimeException e) {
                return ResponseEntity.status(400).body(new ResDTO(e.getMessage()));
            }
        }
    }
