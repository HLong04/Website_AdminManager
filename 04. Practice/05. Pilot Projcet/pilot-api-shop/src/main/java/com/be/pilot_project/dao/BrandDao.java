package com.be.pilot_project.dao;

import com.be.pilot_project.dto.BrandDTO;

import java.util.List;
import java.util.Optional;

public interface BrandDao {
	List<BrandDTO> findAllWithProvince();
	List<BrandDTO> findActiveWithProvince();
	Optional<BrandDTO> findByIdWithProvince(Integer branchId);
}
