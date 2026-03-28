package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.PatientDashboardDTO;
import com.example.cabinetPilot.demo.services.IserviceDashboard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/dashboard")
public class DashboardController {
    @Autowired
    IserviceDashboard serviceDashboard;
    @GetMapping("/patient/{id}")
    public ResponseEntity<?> getPatientDash(@PathVariable("id")int id){
        try{
            PatientDashboardDTO dto=serviceDashboard.getPatientDashboard(id);
            return ResponseEntity.ok(dto);
        }catch (RuntimeException e){
            return ResponseEntity.status(404).body(e.getMessage());
        }

    }
    @GetMapping("/docId")
    public int getDocID(){
        return serviceDashboard.getdocId();
    }
}
