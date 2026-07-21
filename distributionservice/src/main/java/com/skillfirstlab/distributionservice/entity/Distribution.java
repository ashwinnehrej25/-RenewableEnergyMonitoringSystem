package com.skillfirstlab.distributionservice.entity;

import jakarta.persistence.*;

@Entity
public class Distribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double requiredPower;

    private double solarPowerUsed;

    private double windPowerUsed;

    private double batteryPowerUsed;

    private String message;

    public Distribution() {
    }

    public Distribution(Long id, double requiredPower, double solarPowerUsed,
                        double windPowerUsed, double batteryPowerUsed,
                        String message) {
        this.id = id;
        this.requiredPower = requiredPower;
        this.solarPowerUsed = solarPowerUsed;
        this.windPowerUsed = windPowerUsed;
        this.batteryPowerUsed = batteryPowerUsed;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getRequiredPower() {
        return requiredPower;
    }

    public void setRequiredPower(double requiredPower) {
        this.requiredPower = requiredPower;
    }

    public double getSolarPowerUsed() {
        return solarPowerUsed;
    }

    public void setSolarPowerUsed(double solarPowerUsed) {
        this.solarPowerUsed = solarPowerUsed;
    }

    public double getWindPowerUsed() {
        return windPowerUsed;
    }

    public void setWindPowerUsed(double windPowerUsed) {
        this.windPowerUsed = windPowerUsed;
    }

    public double getBatteryPowerUsed() {
        return batteryPowerUsed;
    }

    public void setBatteryPowerUsed(double batteryPowerUsed) {
        this.batteryPowerUsed = batteryPowerUsed;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}