package com.example.cabinetPilot.demo.entities;

import jakarta.persistence.ElementCollection;

import java.util.List;

public class ModifyDossierDTO {
    private String groupeSanguin;
    private List<String> allergies;
    private List<String> antecedentsMedicaux;
    private List<String> maladiesChroniques;

    public ModifyDossierDTO(List<String> allergies, List<String> antecedentsMedicaux, String groupeSanguin, List<String> maladiesChroniques) {
        this.allergies = allergies;
        this.antecedentsMedicaux = antecedentsMedicaux;
        this.groupeSanguin = groupeSanguin;
        this.maladiesChroniques = maladiesChroniques;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }

    public List<String> getAntecedentsMedicaux() {
        return antecedentsMedicaux;
    }

    public void setAntecedentsMedicaux(List<String> antecedentsMedicaux) {
        this.antecedentsMedicaux = antecedentsMedicaux;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public List<String> getMaladiesChroniques() {
        return maladiesChroniques;
    }

    public void setMaladiesChroniques(List<String> maladiesChroniques) {
        this.maladiesChroniques = maladiesChroniques;
    }
}
