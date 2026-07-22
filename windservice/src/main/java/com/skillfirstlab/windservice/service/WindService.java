package com.skillfirstlab.windservice.service;

import com.skillfirstlab.windservice.entity.WindTurbine;
import com.skillfirstlab.windservice.exception.WindTurbineNotFoundException;
import com.skillfirstlab.windservice.repository.WindRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WindService {

    @Autowired
    private WindRepository windRepository;

    public WindTurbine saveWindTurbine(WindTurbine windTurbine) {
        return windRepository.save(windTurbine);
    }

    public List<WindTurbine> getAllWindTurbines() {
        return windRepository.findAll();
    }

    public WindTurbine getWindTurbineById(Long id) {
        return windRepository.findById(id)
                .orElseThrow(() -> new WindTurbineNotFoundException("Wind Turbine Not Found"));
    }

    public WindTurbine updateWindTurbine(Long id, WindTurbine windTurbine) {

        WindTurbine turbine = windRepository.findById(id)
                .orElseThrow(() -> new WindTurbineNotFoundException("Wind Turbine Not Found"));

        turbine.setDeviceName(windTurbine.getDeviceName());
        turbine.setLocation(windTurbine.getLocation());
        turbine.setCapacity(windTurbine.getCapacity());
        turbine.setCurrentOutput(windTurbine.getCurrentOutput());
        turbine.setStatus(windTurbine.getStatus());

        return windRepository.save(turbine);
    }

    public String deleteWindTurbine(Long id) {

        WindTurbine turbine = windRepository.findById(id)
                .orElseThrow(() -> new WindTurbineNotFoundException("Wind Turbine Not Found"));

        windRepository.delete(turbine);

        return "Wind Turbine Deleted Successfully";
    }

    // New Method - Retrieve Faulty Wind Turbines
    public List<WindTurbine> getFaultTurbines() {
        return windRepository.findByStatus("FAULT");
    }

}