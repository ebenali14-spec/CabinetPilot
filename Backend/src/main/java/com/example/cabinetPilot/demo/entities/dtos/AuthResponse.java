package com.example.cabinetPilot.demo.entities.dtos;

import com.example.cabinetPilot.demo.enums.UserRole;

public class AuthResponse {
    private String message;
    private UserRole role;
    private int id;

    public AuthResponse(String message, UserRole role, int id) {
        this.message = message;
        this.role = role;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }



    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
