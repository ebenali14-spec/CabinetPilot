package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.ChangeDispoCreneau;
import com.example.cabinetPilot.demo.entities.Creneau;
import com.example.cabinetPilot.demo.entities.CreneauDTO;
import com.example.cabinetPilot.demo.entities.CreneauGenerateDTO;
import com.example.cabinetPilot.demo.services.ICreneauService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/creneau")
public class CreneauController {
    @Autowired
    ICreneauService creneauService;
//genenartion creneaux
    @PostMapping("/generate")
    public ResponseEntity<?> generate(@RequestBody CreneauGenerateDTO dto){
        try{
            List<CreneauDTO> creneaux=creneauService.generateCreneaux(dto);
            return ResponseEntity.ok(creneaux);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //get all creneaux
    @GetMapping("/all")
    public List<CreneauDTO> getAll(){
        return creneauService.getAllCreneaux();
    }
    // modif disponible de creneau
    @PostMapping("/changeDisponibility")
    public ResponseEntity<?> updateDisponibilite(@RequestBody ChangeDispoCreneau dto) {
        try {
            creneauService.updateDisponibilite(dto);
            return ResponseEntity.ok(Map.of("message", "Mise à jour réussie"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
