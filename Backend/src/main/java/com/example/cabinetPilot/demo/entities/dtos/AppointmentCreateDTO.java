package com.example.cabinetPilot.demo.entities.dtos;

public class AppointmentCreateDTO {
    private int idCreneau;
    private int idDoctor;
    private int idPatient;

    public AppointmentCreateDTO(int idCreneau, int idDoctor, int idPatient) {
        this.idCreneau = idCreneau;
        this.idDoctor = idDoctor;
        this.idPatient = idPatient;
    }

    public int getIdCreneau() {
        return idCreneau;
    }

    public void setIdCreneau(int idCreneau) {
        this.idCreneau = idCreneau;
    }

    public int getIdDoctor() {
        return idDoctor;
    }

    public void setIdDoctor(int idDoctor) {
        this.idDoctor = idDoctor;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }
}
