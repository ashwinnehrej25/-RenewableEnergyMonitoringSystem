package com.skillfirstlab.distributionservice.service;

import com.skillfirstlab.distributionservice.dto.BatteryDTO;
import com.skillfirstlab.distributionservice.dto.DailyReportDTO;
import com.skillfirstlab.distributionservice.dto.SolarPanelDTO;
import com.skillfirstlab.distributionservice.dto.WindTurbineDTO;
import com.skillfirstlab.distributionservice.entity.Distribution;
import com.skillfirstlab.distributionservice.repository.DistributionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class DistributionService {

    @Autowired
    private DistributionRepository distributionRepository;

    @Autowired
    private RestTemplate restTemplate;

    public Distribution balancePower(double requiredPower) {

        SolarPanelDTO solar = restTemplate.getForObject(
                "http://localhost:8081/solar-panels/1",
                SolarPanelDTO.class);

        WindTurbineDTO wind = restTemplate.getForObject(
                "http://localhost:8082/wind-turbines/1",
                WindTurbineDTO.class);

        BatteryDTO battery = restTemplate.getForObject(
                "http://localhost:8083/battery/1",
                BatteryDTO.class);

        double solarUsed = 0;
        double windUsed = 0;
        double batteryUsed = 0;

        double remainingPower = requiredPower;

        // Use Solar Power
        if (solar != null) {
            solarUsed = Math.min(solar.getCurrentGeneration(), remainingPower);
            remainingPower = remainingPower - solarUsed;
        }

        // Use Wind Power
        if (remainingPower > 0 && wind != null) {
            windUsed = Math.min(wind.getCurrentOutput(), remainingPower);
            remainingPower = remainingPower - windUsed;
        }

        // Use Battery Power
        if (remainingPower > 0 && battery != null) {
            batteryUsed = remainingPower;
            remainingPower = 0;
        }

        Distribution distribution = new Distribution();

        distribution.setRequiredPower(requiredPower);
        distribution.setSolarPowerUsed(solarUsed);
        distribution.setWindPowerUsed(windUsed);
        distribution.setBatteryPowerUsed(batteryUsed);

        if (remainingPower == 0) {
            distribution.setMessage("Power Distributed Successfully");
        } else {
            distribution.setMessage("Power Not Sufficient");
        }

        return distributionRepository.save(distribution);
    }

    // New Method - Generate Daily Report
    public DailyReportDTO generateDailyReport() {

        SolarPanelDTO solar = restTemplate.getForObject(
                "http://localhost:8081/solar-panels/1",
                SolarPanelDTO.class);

        WindTurbineDTO wind = restTemplate.getForObject(
                "http://localhost:8082/wind-turbines/1",
                WindTurbineDTO.class);

        BatteryDTO battery = restTemplate.getForObject(
                "http://localhost:8083/battery/1",
                BatteryDTO.class);

        DailyReportDTO report = new DailyReportDTO();

        double solarPower = 0;
        double windPower = 0;
        double batteryCharge = 0;

        if (solar != null) {
            solarPower = solar.getCurrentGeneration();
        }

        if (wind != null) {
            windPower = wind.getCurrentOutput();
        }

        if (battery != null) {
            batteryCharge = battery.getChargePercentage();
        }

        report.setTotalSolarPower(solarPower);
        report.setTotalWindPower(windPower);
        report.setBatteryCharge(batteryCharge);
        report.setTotalAvailablePower(solarPower + windPower);
        report.setMessage("Daily Report Generated Successfully");

        return report;
    }

    // Get all distributions
    public List<Distribution> getAllDistribution() {
        return distributionRepository.findAll();
    }

    // Get distribution by ID
    public Distribution getDistributionById(Long id) {
        return distributionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Distribution not found"));
    }

    // Save distribution
    public Distribution saveDistribution(Distribution distribution) {
        return distributionRepository.save(distribution);
    }

    // Update distribution
    public Distribution updateDistribution(Long id, Distribution distribution) {

        Distribution existing = distributionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Distribution not found"));

        existing.setRequiredPower(distribution.getRequiredPower());
        existing.setSolarPowerUsed(distribution.getSolarPowerUsed());
        existing.setWindPowerUsed(distribution.getWindPowerUsed());
        existing.setBatteryPowerUsed(distribution.getBatteryPowerUsed());
        existing.setMessage(distribution.getMessage());

        return distributionRepository.save(existing);
    }

    // Delete distribution
    public String deleteDistribution(Long id) {

        distributionRepository.deleteById(id);

        return "Distribution deleted successfully";
    }

}