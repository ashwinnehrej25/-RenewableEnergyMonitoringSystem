package com.skillfirstlab.solarservice.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class SolarPanel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Device Name is required")
    private String deviceName;

    @NotBlank(message = "Location is required")
    private String location;

    @Positive(message = "Capacity should be greater than 0")
    private double capacity;

    @PositiveOrZero(message = "Generation cannot be negative")
    private double currentGeneration;

    @NotBlank(message = "Status is required")
    private String status;

    public SolarPanel() {
    }

    public SolarPanel(Long id, String deviceName, String location, double capacity, double currentGeneration, String status) {
        this.id = id;
        this.deviceName = deviceName;
        this.location = location;
        this.capacity = capacity;
        this.currentGeneration = currentGeneration;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public double getCurrentGeneration() {
        return currentGeneration;
    }

    public void setCurrentGeneration(double currentGeneration) {
        this.currentGeneration = currentGeneration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}