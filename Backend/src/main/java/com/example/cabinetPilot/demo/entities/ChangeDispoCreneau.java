package com.example.cabinetPilot.demo.entities;

public class ChangeDispoCreneau {
    private int idDTO; // Utilisation de Long pour la compatibilité JPA/Hibernate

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
