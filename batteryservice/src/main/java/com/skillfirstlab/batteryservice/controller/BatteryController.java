package com.skillfirstlab.batteryservice.controller;

import com.skillfirstlab.batteryservice.entity.Battery;
import com.skillfirstlab.batteryservice.service.BatteryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/battery")
public class BatteryController {

    @Autowired
    private BatteryService batteryService;

    @PostMapping
    public Battery saveBattery(@Valid @RequestBody Battery battery) {
        return batteryService.saveBattery(battery);
    }

    @GetMapping
    public List<Battery> getAllBattery() {
        return batteryService.getAllBattery();
    }

    @GetMapping("/{id}")
    public Battery getBatteryById(@PathVariable Long id) {
        return batteryService.getBatteryById(id);
    }

    // New API - Get Faulty Batteries
    @GetMapping("/faults")
    public List<Battery> getFaultBatteries() {
        return batteryService.getFaultBatteries();
    }
    // New API - Charge Battery
    @PutMapping("/{id}/charge")
    public Battery chargeBattery(@PathVariable Long id,
                                 @RequestParam double amount) {

        return batteryService.chargeBattery(id, amount);
    }
    // New API - Discharge Battery
    @PutMapping("/{id}/discharge")
    public Battery dischargeBattery(@PathVariable Long id,
                                    @RequestParam double amount) {

        return batteryService.dischargeBattery(id, amount);
    }

    @PutMapping("/{id}")
    public Battery updateBattery(@PathVariable Long id,
                                 @Valid @RequestBody Battery battery) {
        return batteryService.updateBattery(id, battery);
    }

    @DeleteMapping("/{id}")
    public String deleteBattery(@PathVariable Long id) {
        return batteryService.deleteBattery(id);
    }

}