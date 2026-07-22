package com.skillfirstlab.windservice.controller;

import com.skillfirstlab.windservice.entity.WindTurbine;
import com.skillfirstlab.windservice.service.WindService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wind-turbines")
public class WindController {

    @Autowired
    private WindService windService;

    @PostMapping
    public WindTurbine saveWindTurbine(@Valid @RequestBody WindTurbine windTurbine) {
        return windService.saveWindTurbine(windTurbine);
    }

    @GetMapping
    public List<WindTurbine> getAllWindTurbines() {
        return windService.getAllWindTurbines();
    }

    @GetMapping("/{id}")
    public WindTurbine getWindTurbineById(@PathVariable Long id) {
        return windService.getWindTurbineById(id);
    }

    // New API - Get Faulty Wind Turbines
    @GetMapping("/faults")
    public List<WindTurbine> getFaultTurbines() {
        return windService.getFaultTurbines();
    }

    @PutMapping("/{id}")
    public WindTurbine updateWindTurbine(@PathVariable Long id,
                                         @Valid @RequestBody WindTurbine windTurbine) {
        return windService.updateWindTurbine(id, windTurbine);
    }

    @DeleteMapping("/{id}")
    public String deleteWindTurbine(@PathVariable Long id) {
        return windService.deleteWindTurbine(id);
    }
}