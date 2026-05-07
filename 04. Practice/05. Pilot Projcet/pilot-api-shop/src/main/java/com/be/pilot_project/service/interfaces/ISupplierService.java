package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.SupplierDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ISupplierService {
	Page<SupplierDTO> getAll(Pageable pageable);
	
	Page<SupplierDTO> searchByName(String keyword, Pageable pageable);
	
	SupplierDTO getById(Integer id);
	
	SupplierDTO create(SupplierDTO dto);
	
	SupplierDTO update(Integer id, SupplierDTO dto);
	
	void delete(Integer id);
}
