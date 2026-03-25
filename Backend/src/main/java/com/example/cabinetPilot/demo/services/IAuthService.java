package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.User;

public interface IAuthService {
    User loginPatient(String login, String password);
    User loginDocStaff(String login, String password);

    Patient registerPatient(Patient patient);
    User findUserById(int id);


}
