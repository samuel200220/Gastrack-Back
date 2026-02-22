package com.example.gastrack.model;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private Integer idUser;
    private String email;
    private String displayName;
    private int nombreOccupant;
    private String utilisation;
    private Date createdAt;
    private Date updatedAt;
    public Integer getIdUser() {
        return idUser;
    }
    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDisplayName() {
        return displayName;
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
    public int getNombreOccupant() {
        return nombreOccupant;
    }
    public void setNombreOccupant(int nombreOccupant) {
        this.nombreOccupant = nombreOccupant;
    }
    public String getUtilisation() {
        return utilisation;
    }
    public void setUtilisation(String utilisation) {
        this.utilisation = utilisation;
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
