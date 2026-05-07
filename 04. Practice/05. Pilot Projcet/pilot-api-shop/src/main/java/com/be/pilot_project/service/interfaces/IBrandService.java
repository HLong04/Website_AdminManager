package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.BrandDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBrandService {
	Page<BrandDTO> getAll(Pageable pageable);
	
	BrandDTO getById(Integer id);
	
	BrandDTO create(BrandDTO dto);
	
	BrandDTO update(Integer id, BrandDTO dto);
	
	void activate(Integer id);
	
	void deactivate(Integer id);
	
	void delete(Integer id);
}
