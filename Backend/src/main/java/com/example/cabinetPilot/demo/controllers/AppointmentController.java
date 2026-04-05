package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentCreateDTO;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.dtos.ResDTO;
import com.example.cabinetPilot.demo.services.IAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rdvs")
@CrossOrigin(origins = "http://localhost:4200")
public class AppointmentController {
    @Autowired
    IAppointmentService appointmentService;

    //creation appointment
    @PostMapping()
    public ResponseEntity<ResDTO> addAppointment(@RequestBody  AppointmentCreateDTO dto){
        try{
            Appointment app=appointmentService.createAppointment(dto);
            return ResponseEntity.ok(new ResDTO("Rendezvous pris avec succès "));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }

    }

    //get all appointments by idPatient
    @GetMapping("/patient/{id}")
    public List<AppointmentDTO> getAllApointmentsByPatient(@PathVariable("id") int id){
        return appointmentService.getAppointmentsByIdPatient(id);
    }

    // get all apointments all users
    @GetMapping()
    public List<AppointmentDTO> getAllApointments(){
        return appointmentService.getAllApointments();
    }

    //cancel appointment
    @PutMapping("/{id}")
    public ResponseEntity<ResDTO> cancelAppointment(@PathVariable("id") int id){
        try{
            Appointment appointment=appointmentService.cancelAppointment(id);
            return ResponseEntity.ok(new ResDTO("Le rendez vous est annulé avec succès "));
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
    // delete appointment
    @DeleteMapping("{id}")
    public ResponseEntity<ResDTO> deleteAppointment(@PathVariable("id") int id){
        try{
            if(appointmentService.deleteAppointment(id))
                return ResponseEntity.ok(new ResDTO("rdv supprimé avec success"));
            return ResponseEntity.badRequest().body(new ResDTO("Erreur de suppression du rdv"));
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }
}
