package com.skillfirstlab.distributionservice.controller;

import com.skillfirstlab.distributionservice.dto.DailyReportDTO;
import com.skillfirstlab.distributionservice.entity.Distribution;
import com.skillfirstlab.distributionservice.service.DistributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/distribution")
public class DistributionController {

    @Autowired
    private DistributionService distributionService;

    @PostMapping("/balance")
    public Distribution balancePower(@RequestParam double requiredPower) {
        return distributionService.balancePower(requiredPower);
    }

    // New API - Generate Daily Report
    @GetMapping("/report")
    public DailyReportDTO generateDailyReport() {
        return distributionService.generateDailyReport();
    }

    @GetMapping
    public List<Distribution> getAllDistribution() {
        return distributionService.getAllDistribution();
    }

    @GetMapping("/{id}")
    public Distribution getDistributionById(@PathVariable Long id) {
        return distributionService.getDistributionById(id);
    }
}