package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Appointment;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentCreateDTO;
import com.example.cabinetPilot.demo.entities.dtos.AppointmentDTO;

import java.util.List;

public interface IAppointmentService {
    public Appointment createAppointment(AppointmentCreateDTO createDTO);
    public List<AppointmentDTO> getAppointmentsByIdPatient(int id );
    public List<AppointmentDTO> getAllApointments();
    public Appointment cancelAppointment(int id);
    public boolean deleteAppointment(int id);
}
