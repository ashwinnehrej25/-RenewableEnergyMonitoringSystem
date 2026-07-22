package com.skillfirstlab.windservice.repository;

import com.skillfirstlab.windservice.entity.WindTurbine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WindRepository extends JpaRepository<WindTurbine, Long> {

    List<WindTurbine> findByStatus(String status);

}