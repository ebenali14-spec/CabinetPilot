package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.entities.AppointmentCreateDTO;
import com.example.cabinetPilot.demo.entities.AppointmentDTO;
import com.example.cabinetPilot.demo.entities.CreneauDTO;

import java.util.List;

public interface IAppointmentService {
    Appointment createAppointment(AppointmentCreateDTO createDTO);
    List<AppointmentDTO> getAppointmentsByIdPatient(int id );
}
