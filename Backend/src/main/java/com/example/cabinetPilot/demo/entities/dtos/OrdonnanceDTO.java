package com.example.cabinetPilot.demo.entities.dtos;

import java.util.List;

public class OrdonnanceDTO {

    private List<String> medicaments;

    public List<String> getMedicaments() {
        return medicaments;
    }

    public void setMedicaments(List<String> medicaments) {
        this.medicaments = medicaments;
    }

    public OrdonnanceDTO(List<String> medicaments) {
        this.medicaments = medicaments;
    }
}
