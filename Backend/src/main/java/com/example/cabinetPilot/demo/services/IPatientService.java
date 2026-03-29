package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Patient;

import java.util.List;

public interface IPatientService {
    public List<Patient> getAllPatients();
}