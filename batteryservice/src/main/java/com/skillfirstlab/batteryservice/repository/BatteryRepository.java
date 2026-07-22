package com.skillfirstlab.batteryservice.repository;

import com.skillfirstlab.batteryservice.entity.Battery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BatteryRepository extends JpaRepository<Battery, Long> {

    List<Battery> findByStatus(String status);

}