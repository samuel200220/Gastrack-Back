package com.example.gastrack.model;

import lombok.Data; 
import java.util.Date;

@Data
public class Bluetooth {
    private String id;
    private String nomBluetooth;
    private String addresseMac;
    private boolean connexion;
    private Date createdAt;
    private Date updatedAt;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomBluetooth() {
        return nomBluetooth;
    }

    public void setNomBluetooth(String nomBluetooth) {
        this.nomBluetooth = nomBluetooth;
    }

    public String getAddresseMac() {
        return addresseMac;
    }

    public void setAddresseMac(String addresseMac) {
        this.addresseMac = addresseMac;
    }

    public boolean isConnexion() {
        return connexion;
    }

    public void setConnexion(boolean connexion) {
        this.connexion = connexion;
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
