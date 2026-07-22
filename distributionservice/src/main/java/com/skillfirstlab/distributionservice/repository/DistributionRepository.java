package com.skillfirstlab.distributionservice.repository;

import com.skillfirstlab.distributionservice.entity.Distribution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributionRepository extends JpaRepository<Distribution, Long> {

}