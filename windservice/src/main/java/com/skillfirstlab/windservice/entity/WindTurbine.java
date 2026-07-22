package com.skillfirstlab.windservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class WindTurbine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Device Name is Required")
    private String deviceName;

    @NotBlank(message = "Location is Required")
    private String location;

    @Positive(message = "Capacity must be greater than 0")
    private double capacity;

    @PositiveOrZero(message = "Current Output cannot be negative")
    private double currentOutput;

    @NotBlank(message = "Status is Required")
    private String status;

    public WindTurbine() {
    }

    public WindTurbine(Long id, String deviceName, String location, double capacity, double currentOutput, String status) {
        this.id = id;
        this.deviceName = deviceName;
        this.location = location;
        this.capacity = capacity;
        this.currentOutput = currentOutput;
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

    public double getCurrentOutput() {
        return currentOutput;
    }

    public void setCurrentOutput(double currentOutput) {
        this.currentOutput = currentOutput;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}