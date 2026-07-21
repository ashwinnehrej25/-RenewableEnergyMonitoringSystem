package com.skillfirstlab.distributionservice.dto;

public class BatteryDTO {

    private Long id;
    private String batteryName;
    private String location;
    private double capacity;
    private double chargePercentage;
    private String status;

    public BatteryDTO() {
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