package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.dtos.AuthResponse;
import com.example.cabinetPilot.demo.entities.dtos.LoginRequest;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.User;
import com.example.cabinetPilot.demo.enums.UserRole;
import com.example.cabinetPilot.demo.services.IAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    @Autowired
    private IAuthService authService;

    //Inscription patient
    @PostMapping("/patient/register")
    public ResponseEntity<?> register(@RequestBody Patient patient){
        try{
            //pat issue du front sans role
            patient.setRole(UserRole.patient);
            Patient saved=authService.registerPatient(patient);
            return ResponseEntity.ok(new AuthResponse("Inscription réussie",UserRole.patient,saved.getIdUser()));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Login Patient
    @PostMapping("/patient/login")
    public ResponseEntity<?> loginPatient(@RequestBody LoginRequest request){
        try{
            User user=authService.loginPatient(request.getLogin(),request.getPassword());
            return ResponseEntity.ok(new AuthResponse("Connexion réussie",user.getRole(),user.getIdUser()));
        } catch (RuntimeException e){
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    //login Doc & staff
    @PostMapping("/docStaff/login")
    public ResponseEntity<?> loginDocStaff(@RequestBody LoginRequest request){
        try{
            User user=authService.loginDocStaff(request.getLogin(), request.getPassword());
            return ResponseEntity.ok(new AuthResponse("Connexion réussie",user.getRole(),user.getIdUser()));
        } catch (RuntimeException e){
            return ResponseEntity.status(401).body(e.getMessage());
        }


    }
    //user infos
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserByID(@PathVariable int id){
        try{
            User user=authService.findUserById(id);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e){
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
