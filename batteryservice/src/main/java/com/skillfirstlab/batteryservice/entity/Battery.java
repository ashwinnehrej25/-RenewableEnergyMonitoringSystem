package com.skillfirstlab.batteryservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Battery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Battery Name is Required")
    private String batteryName;

    @NotBlank(message = "Location is Required")
    private String location;

    @Positive(message = "Capacity must be greater than 0")
    private double capacity;

    @Min(value = 0, message = "Charge Percentage cannot be less than 0")
    @Max(value = 100, message = "Charge Percentage cannot be greater than 100")
    private double chargePercentage;

    @NotBlank(message = "Status is Required")
    private String status;

    public Battery() {
    }

    public Battery(Long id, String batteryName, String location, double capacity,
                   double chargePercentage, String status) {
        this.id = id;
        this.batteryName = batteryName;
        this.location = location;
        this.capacity = capacity;
        this.chargePercentage = chargePercentage;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBatteryName() {
        return batteryName;
    }

    public void setBatteryName(String batteryName) {
        this.batteryName = batteryName;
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

    public double getChargePercentage() {
        return chargePercentage;
    }

    public void setChargePercentage(double chargePercentage) {
        this.chargePercentage = chargePercentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}