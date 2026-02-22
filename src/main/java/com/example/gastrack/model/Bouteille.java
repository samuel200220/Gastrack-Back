package com.example.gastrack.model;

import lombok.Data;
import java.util.Date;

@Data
public class Bouteille {
    private Integer id;
    private double poids;
    private String frequenceCuisine;
    private double niveauInitial;
    private double niveauActuel;
    private int joursRestants;
    private String etat;
    private int alertesRecentes;
    
    // Using simple strings for paths or IDs for simplicity with Firestore Admin SDK
    private String userPath; 
    private String bluetoothPath;
    
    private Date createdAt;
    private Date updatedAt;
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public String getFrequenceCuisine() {
        return frequenceCuisine;
    }

    public void setFrequenceCuisine(String frequenceCuisine) {
        this.frequenceCuisine = frequenceCuisine;
    }

    public double getNiveauInitial() {
        return niveauInitial;
    }

    public void setNiveauInitial(double niveauInitial) {
        this.niveauInitial = niveauInitial;
    }

    public double getNiveauActuel() {
        return niveauActuel;
    }

    public void setNiveauActuel(double niveauActuel) {
        this.niveauActuel = niveauActuel;
    }

    public int getJoursRestants() {
        return joursRestants;
    }

    public void setJoursRestants(int joursRestants) {
        this.joursRestants = joursRestants;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getAlertesRecentes() {
        return alertesRecentes;
    }

    public void setAlertesRecentes(int alertesRecentes) {
        this.alertesRecentes = alertesRecentes;
    }

    public String getUserPath() {
        return userPath;
    }

    public void setUserPath(String userPath) {
        this.userPath = userPath;
    }

    public String getBluetoothPath() {
        return bluetoothPath;
    }

    public void setBluetoothPath(String bluetoothPath) {
        this.bluetoothPath = bluetoothPath;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}
