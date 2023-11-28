package com.example.healxercise;

import java.time.LocalDate;

public class UserPhysicalInfo {
    private String email;
    private String theDate;
    private Float weight;
    private Float fatMass;
    private Float muscleMass;

    public UserPhysicalInfo() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTheDate() {
        return theDate;
    }

    public void setTheDate(LocalDate theDate) {
        this.theDate = String.valueOf(theDate);
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getFatMass() {
        return fatMass;
    }

    public void setFatMass(Float fatMass) {
        this.fatMass = fatMass;
    }

    public Float getMuscleMass() {
        return muscleMass;
    }

    public void setMuscleMass(Float muscleMass) {
        this.muscleMass = muscleMass;
    }
}
