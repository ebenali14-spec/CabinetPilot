package com.example.cabinetPilot.demo.controllers;

import com.example.cabinetPilot.demo.services.ICreneauService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/creneau")
public class CreneauController {
    @Autowired
    ICreneauService creneauService;

    @PostMapping("/generate")

}
