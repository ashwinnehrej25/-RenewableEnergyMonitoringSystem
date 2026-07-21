package com.skillfirstlab.distributionservice.controller;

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

    @GetMapping
    public List<Distribution> getAllDistribution() {
        return distributionService.getAllDistribution();
    }

    @GetMapping("/{id}")
    public Distribution getDistributionById(@PathVariable Long id) {
        return distributionService.getDistributionById(id);
    }
}