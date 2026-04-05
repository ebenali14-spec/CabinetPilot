package com.example.cabinetPilot.demo.entities.dtos;

public class ChangeDispoCreneau {
    private int idDTO;

    private boolean disponible;

    public ChangeDispoCreneau(boolean disponible, int idDTO) {
        this.disponible = disponible;
        this.idDTO = idDTO;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getIdDTO() {
        return idDTO;
    }

    public void setIdDTO(int idDTO) {
        this.idDTO = idDTO;
    }
}
