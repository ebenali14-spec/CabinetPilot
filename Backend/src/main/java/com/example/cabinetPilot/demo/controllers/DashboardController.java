package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.dtos.DoctorDashboardDTO;
import com.example.cabinetPilot.demo.entities.dtos.PatientDashboardDTO;
import com.example.cabinetPilot.demo.entities.dtos.ResDTO;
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
    @GetMapping("/doctor/{id}")
    public ResponseEntity<?> getDashDoc(@PathVariable("id") int id){
        try{
            DoctorDashboardDTO dc=serviceDashboard.getDoctorDashboard(id);
            return ResponseEntity.ok(dc);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
    @GetMapping("/staff/{id}")
    public ResponseEntity<?> getDashStaff(@PathVariable("id") int id){
        try{
            DoctorDashboardDTO dc=serviceDashboard.getStaffDashboard(id);
            return ResponseEntity.ok(dc);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
}
