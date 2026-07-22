package com.skillfirstlab.solarservice.controller;

import com.skillfirstlab.solarservice.entity.SolarPanel;
import com.skillfirstlab.solarservice.service.SolarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solar-panels")
public class SolarController {

    @Autowired
    private SolarService solarService;

    @PostMapping
    public SolarPanel saveSolarPanel(@Valid @RequestBody SolarPanel solarPanel) {
        return solarService.saveSolarPanel(solarPanel);
    }

    @GetMapping
    public List<SolarPanel> getAllSolarPanels() {
        return solarService.getAllSolarPanels();
    }

    @GetMapping("/{id}")
    public SolarPanel getSolarPanelById(@PathVariable Long id) {
        return solarService.getSolarPanelById(id);
    }

    // New API - Get Faulty Solar Panels
    @GetMapping("/faults")
    public List<SolarPanel> getFaultPanels() {
        return solarService.getFaultPanels();
    }

    @PutMapping("/{id}")
    public SolarPanel updateSolarPanel(@PathVariable Long id,
                                       @Valid @RequestBody SolarPanel solarPanel) {

        return solarService.updateSolarPanel(id, solarPanel);
    }

    @DeleteMapping("/{id}")
    public String deleteSolarPanel(@PathVariable Long id) {
        return solarService.deleteSolarPanel(id);
    }

}