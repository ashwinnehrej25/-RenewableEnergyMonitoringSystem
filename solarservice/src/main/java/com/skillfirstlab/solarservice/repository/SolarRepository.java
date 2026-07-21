package com.skillfirstlab.solarservice.repository;

import com.skillfirstlab.solarservice.entity.SolarPanel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolarRepository extends JpaRepository<SolarPanel, Long> {

}