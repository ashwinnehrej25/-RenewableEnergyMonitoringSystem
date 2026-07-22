package com.skillfirstlab.solarservice.repository;

import com.skillfirstlab.solarservice.entity.SolarPanel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolarRepository extends JpaRepository<SolarPanel, Long> {

    List<SolarPanel> findByStatus(String status);

}