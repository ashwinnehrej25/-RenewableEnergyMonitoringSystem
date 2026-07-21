package com.skillfirstlab.windservice.repository;

import com.skillfirstlab.windservice.entity.WindTurbine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WindRepository extends JpaRepository<WindTurbine, Long> {

}