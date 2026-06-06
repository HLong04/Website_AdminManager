package com.be.api_pilot.repository;

import com.be.api_pilot.entity.BrandEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<BrandEntity, Integer> {
	Boolean existsByBrandName(String brandName);
	Boolean existsByBrandNameAndBrandIdNot(String brandName, Integer brandId);
	Page<BrandEntity> findByBrandNameContainingIgnoreCase(String brandName, Pageable pageable);
	Page<BrandEntity> findByStatusTrue(Pageable pageable);
	Integer countByStatusTrue();
}
