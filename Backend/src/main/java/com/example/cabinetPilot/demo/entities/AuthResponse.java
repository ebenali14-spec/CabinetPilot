package com.example.cabinetPilot.demo.entities;

public class AuthResponse {
    private String message;
    private String role;
    private int id;

    public AuthResponse(String message, String role, int id) {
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



    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
