package com.example.gastrack.model;

import lombok.Data;

import java.util.Date;

@Data
public class Mesure {
    private Integer id;
    private double batteriePourcentage;
    private double gazPourcentage;
    private Date dateMesure;
    private Date createdAt;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public double getBatteriePourcentage() {
        return batteriePourcentage;
    }
    public void setBatteriePourcentage(double batteriePourcentage) {
        this.batteriePourcentage = batteriePourcentage;
    }
    public double getGazPourcentage() {
        return gazPourcentage;
    }
    public void setGazPourcentage(double gazPourcentage) {
        this.gazPourcentage = gazPourcentage;
    }
    public Date getDateMesure() {
        return dateMesure;
    }
    public void setDateMesure(Date dateMesure) {
        this.dateMesure = dateMesure;
    }
    public Date getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
