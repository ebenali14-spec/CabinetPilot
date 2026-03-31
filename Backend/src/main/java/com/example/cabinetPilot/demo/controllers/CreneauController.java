package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.dtos.ChangeDispoCreneau;
import com.example.cabinetPilot.demo.dtos.CreneauDTO;
import com.example.cabinetPilot.demo.dtos.CreneauGenerateDTO;
import com.example.cabinetPilot.demo.entities.ResDTO;
import com.example.cabinetPilot.demo.services.ICreneauService;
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
    @PutMapping("/{id}")
    public ResponseEntity<ResDTO> updateDisponibilite(@RequestBody boolean disponibilite,@PathVariable("id") int id) {
        try {
            creneauService.updateDisponibilite(disponibilite,id);
            return ResponseEntity.ok(new ResDTO("Modification effectuée avec succès "));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ResDTO(e.getMessage()));
        }
    }

}
