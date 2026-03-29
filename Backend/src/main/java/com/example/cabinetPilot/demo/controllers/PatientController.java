package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.PatientDTO;
import com.example.cabinetPilot.demo.services.IPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/patient")
@CrossOrigin(origins = "http://localhost:4200")
public class PatientController {
    @Autowired
    private IPatientService patientService;
    @GetMapping("/all")
    public List<PatientDTO> getAllPatientst(){
        return patientService.getAllPatients().stream()
                .map(PatientDTO::new)
                .collect(Collectors.toList());
    }

}
