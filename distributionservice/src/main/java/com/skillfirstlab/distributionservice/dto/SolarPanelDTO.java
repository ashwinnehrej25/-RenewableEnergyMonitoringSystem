package com.skillfirstlab.distributionservice.dto;

public class SolarPanelDTO {

    private Long id;
    private String deviceName;
    private String location;
    private double capacity;
    private double currentGeneration;
    private String status;

    public SolarPanelDTO() {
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