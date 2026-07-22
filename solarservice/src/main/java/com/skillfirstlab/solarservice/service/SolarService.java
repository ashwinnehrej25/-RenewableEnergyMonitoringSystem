package com.skillfirstlab.solarservice.service;

import com.skillfirstlab.solarservice.entity.SolarPanel;
import com.skillfirstlab.solarservice.exception.SolarPanelNotFoundException;
import com.skillfirstlab.solarservice.repository.SolarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolarService {

    @Autowired
    private SolarRepository solarRepository;

    public SolarPanel saveSolarPanel(SolarPanel solarPanel) {
        return solarRepository.save(solarPanel);
    }

    public List<SolarPanel> getAllSolarPanels() {
        return solarRepository.findAll();
    }

    public SolarPanel getSolarPanelById(Long id) {
        return solarRepository.findById(id)
                .orElseThrow(() ->
                        new SolarPanelNotFoundException("Solar Panel not found with id : " + id));
    }

    public SolarPanel updateSolarPanel(Long id, SolarPanel solarPanel) {

        SolarPanel panel = solarRepository.findById(id)
                .orElseThrow(() ->
                        new SolarPanelNotFoundException("Solar Panel not found with id : " + id));

        panel.setDeviceName(solarPanel.getDeviceName());
        panel.setLocation(solarPanel.getLocation());
        panel.setCapacity(solarPanel.getCapacity());
        panel.setCurrentGeneration(solarPanel.getCurrentGeneration());
        panel.setStatus(solarPanel.getStatus());

        return solarRepository.save(panel);
    }

    public String deleteSolarPanel(Long id) {

        SolarPanel panel = solarRepository.findById(id)
                .orElseThrow(() ->
                        new SolarPanelNotFoundException("Solar Panel not found with id : " + id));

        solarRepository.delete(panel);

        return "Solar Panel Deleted Successfully";
    }

    // New Method - Retrieve Faulty Solar Panels
    public List<SolarPanel> getFaultPanels() {
        return solarRepository.findByStatus("FAULT");
    }
}