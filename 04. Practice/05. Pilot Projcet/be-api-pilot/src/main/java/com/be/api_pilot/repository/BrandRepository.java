package com.be.api_pilot.repository;

import com.be.api_pilot.entity.BrandEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<BrandEntity, Integer> {
	Page<BrandEntity> findByBrandNameContainingIgnoreCase(String brandName, Pageable pageable);
}
