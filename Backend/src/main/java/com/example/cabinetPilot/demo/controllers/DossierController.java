package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.dtos.CreateDossierDTO;
import com.example.cabinetPilot.demo.entities.DossierMedical;
import com.example.cabinetPilot.demo.entities.dtos.ResDTO;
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
//get medical rec du patientt
        @GetMapping("/patient/{patientId}")
        public ResponseEntity<?> getDossier(@PathVariable int patientId) {
            try {
                return ResponseEntity.ok(dossierService.getDossierByPatient(patientId));
            } catch (RuntimeException e) {
                return ResponseEntity.status(404).body(e.getMessage());
            }
        }
//creation medical recc
        @PostMapping("/{patientId}")
        public ResponseEntity<ResDTO> creerDossier(
                @PathVariable int patientId,
                @RequestBody CreateDossierDTO dto) {
            try {
                DossierMedical saved = dossierService.creerDossier(patientId, dto);
                return ResponseEntity.status(201).body(new ResDTO("Dossier crééé avec succes"));
            } catch (RuntimeException e) {
                return ResponseEntity.status(400).body(new ResDTO(e.getMessage()));
            }
        }
        // update medical rec (needs to be verified)
        @PutMapping("/{id}")
    public ResponseEntity<ResDTO> updateDossier(@RequestBody  CreateDossierDTO dto,@PathVariable("id") int id){
            try{
                DossierMedical d=dossierService.updateInfos(dto,id);
                return ResponseEntity.ok(new ResDTO("Modifié avec success"));
            }catch (RuntimeException e){
                return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
            }

        }
    }
