package com.skillfirstlab.batteryservice.service;

import com.skillfirstlab.batteryservice.entity.Battery;
import com.skillfirstlab.batteryservice.exception.BatteryNotFoundException;
import com.skillfirstlab.batteryservice.repository.BatteryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatteryService {

    @Autowired
    private BatteryRepository batteryRepository;

    public Battery saveBattery(Battery battery) {
        return batteryRepository.save(battery);
    }

    public List<Battery> getAllBattery() {
        return batteryRepository.findAll();
    }

    public Battery getBatteryById(Long id) {
        return batteryRepository.findById(id)
                .orElseThrow(() ->
                        new BatteryNotFoundException("Battery Not Found"));
    }

    public Battery updateBattery(Long id, Battery battery) {

        Battery batteryData = batteryRepository.findById(id)
                .orElseThrow(() ->
                        new BatteryNotFoundException("Battery Not Found"));

        batteryData.setBatteryName(battery.getBatteryName());
        batteryData.setLocation(battery.getLocation());
        batteryData.setCapacity(battery.getCapacity());
        batteryData.setChargePercentage(battery.getChargePercentage());
        batteryData.setStatus(battery.getStatus());

        return batteryRepository.save(batteryData);
    }

    public String deleteBattery(Long id) {

        Battery battery = batteryRepository.findById(id)
                .orElseThrow(() ->
                        new BatteryNotFoundException("Battery Not Found"));

        batteryRepository.delete(battery);

        return "Battery Deleted Successfully";
    }

    // New Method - Retrieve Faulty Batteries
    public List<Battery> getFaultBatteries() {
        return batteryRepository.findByStatus("FAULT");
    }
    // Charge Battery
    public Battery chargeBattery(Long id, double amount) {

        Battery battery = batteryRepository.findById(id)
                .orElseThrow(() ->
                        new BatteryNotFoundException("Battery Not Found"));

        double newCharge = battery.getChargePercentage() + amount;

        if (newCharge > 100) {
            newCharge = 100;
        }

        battery.setChargePercentage(newCharge);

        return batteryRepository.save(battery);
    }
    // Discharge Battery
    public Battery dischargeBattery(Long id, double amount) {

        Battery battery = batteryRepository.findById(id)
                .orElseThrow(() ->
                        new BatteryNotFoundException("Battery Not Found"));

        double newCharge = battery.getChargePercentage() - amount;

        if (newCharge < 0) {
            newCharge = 0;
        }

        battery.setChargePercentage(newCharge);

        return batteryRepository.save(battery);
    }
}