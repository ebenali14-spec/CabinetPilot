package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.entities.ResponseDTO;
import com.example.cabinetPilot.demo.entities.Staff;
import com.example.cabinetPilot.demo.entities.StaffDTO;
import com.example.cabinetPilot.demo.services.IStaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/staff")
public class StaffController {
    @Autowired
    IStaffService staffService;

    //ajout staff
    @PostMapping("/add/{docId}")
    public ResponseEntity<ResponseDTO> addStaff(@RequestBody Staff staff, @PathVariable int docId){
        try {
            Staff saved = staffService.createStaff(staff, docId);
            return ResponseEntity.ok(new ResponseDTO(null, "Staff crée avec success", true));
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(new ResponseDTO("null",e.getMessage(),false));
        }
    }

    // get tout le staff
    @GetMapping("/all")
    public ResponseEntity<List<StaffDTO>> getAllStaffs(){
        List<Staff> staffs=staffService.getAllStaff();
        List<StaffDTO> dtoList=staffs.stream().map(StaffDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    //get staff by Id
    @GetMapping("/{id}")
    public ResponseEntity<?> getStaffById(@PathVariable("id") int id){
        Staff staff=staffService.getStaffById(id);
        if(staff==null)
            return ResponseEntity.ok(null);
        return ResponseEntity.ok(new StaffDTO(staff));
    }

    //update staff
    @PostMapping("/update")
    public ResponseEntity<ResponseDTO<Void>> updateStaff(@RequestBody Staff staff){
        if(staffService.updateStaff(staff))
            return ResponseEntity.ok(new ResponseDTO<>(null,"Staff modifié avec succes",true ));
        return ResponseEntity.badRequest().body(new ResponseDTO<>(null,"Une erreur se produit lors de la modification",false ));
    }

    //delete Staff

    @DeleteMapping("/delete/{id}")
    public boolean deleteStaff(@PathVariable("id") int id){
        return staffService.deleteStaff(id);
    }
}
