package com.skillfirstlab.distributionservice.dto;

public class DailyReportDTO {

    private double totalSolarPower;
    private double totalWindPower;
    private double batteryCharge;
    private double totalAvailablePower;
    private String message;

    public DailyReportDTO() {
    }

    public double getTotalSolarPower() {
        return totalSolarPower;
    }

    public void setTotalSolarPower(double totalSolarPower) {
        this.totalSolarPower = totalSolarPower;
    }

    public double getTotalWindPower() {
        return totalWindPower;
    }

    public void setTotalWindPower(double totalWindPower) {
        this.totalWindPower = totalWindPower;
    }

    public double getBatteryCharge() {
        return batteryCharge;
    }

    public void setBatteryCharge(double batteryCharge) {
        this.batteryCharge = batteryCharge;
    }

    public double getTotalAvailablePower() {
        return totalAvailablePower;
    }

    public void setTotalAvailablePower(double totalAvailablePower) {
        this.totalAvailablePower = totalAvailablePower;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}