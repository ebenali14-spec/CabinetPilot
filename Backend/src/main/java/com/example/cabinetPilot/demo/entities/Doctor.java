package com.example.cabinetPilot.demo.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Doctor extends User {
    private String specialite;
    private String numeroOrdre;

    @OneToOne(mappedBy = "doctor")
    private Cabinet cabinet;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Staff> staffs;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Consultation> consultations;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Patient> patients;
    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL)
    private List<Appointment> appointments;

}
