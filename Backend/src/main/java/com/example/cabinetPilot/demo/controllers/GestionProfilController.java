package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.dtos.CabinetDoctorDTO;
import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.dtos.PatientDTO;
import com.example.cabinetPilot.demo.entities.dtos.ResDTO;
import com.example.cabinetPilot.demo.entities.dtos.StaffDTO;
import com.example.cabinetPilot.demo.services.IGestionProfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/gestionProfil")
public class GestionProfilController {
    @Autowired
    IGestionProfilService gestionProfilService;

    @GetMapping("patient/{id}")
    public ResponseEntity<?>  getInfosPatient(@PathVariable("id") int id){
        try {
            return ResponseEntity.ok(gestionProfilService.getPatient(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
    @PutMapping("/patient")
    public ResponseEntity<ResDTO> updatepatient( @RequestBody PatientDTO patient){
        try {
            Patient p = gestionProfilService.gestionProfilPatient(patient);
            return ResponseEntity.ok(new ResDTO("Modification enregistrée des succès "));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }


    @GetMapping("doctor/{id}")
    public ResponseEntity<?>  getInfosDoc(@PathVariable("id") int id){
        try {
            return ResponseEntity.ok(gestionProfilService.getDoc(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }

    @PutMapping("/doctor")
    public ResponseEntity<ResDTO> updateDoc( @RequestBody CabinetDoctorDTO dto){
        try {
            Doctor doc = gestionProfilService.gestionProfilDoc(dto);
            return ResponseEntity.ok(new ResDTO("Modification enregistrée des succès "));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }


    @GetMapping("/staff/{id}")
    public ResponseEntity<?> getStaff(@PathVariable int id) {
        try {
            return ResponseEntity.ok(gestionProfilService.getStaff(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/staff")
    public ResponseEntity<?> updateStaff(@RequestBody StaffDTO dto) {
        try {
            return ResponseEntity.ok(new ResDTO("Modifications enregistrées avec succès "));
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(new ResDTO(e.getMessage()));
        }
    }
// infos home page(verify with front)
    @GetMapping("/public")
    public ResponseEntity<?> getHomeinfos() {
        try {
            return ResponseEntity.ok(gestionProfilService.getInfosHome());
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(new ResDTO(e.getMessage()));
        }
    }


}
