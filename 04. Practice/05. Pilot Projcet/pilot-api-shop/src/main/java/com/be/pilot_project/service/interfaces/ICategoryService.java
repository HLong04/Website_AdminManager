package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.CategoryDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICategoryService {
	Page<CategoryDTO> getAll(Pageable pageable);
	
	Page<CategoryDTO> searchByName(String keyword, Pageable pageable);
	
	CategoryDTO getById(Integer id);
	
	CategoryDTO create(CategoryDTO dto);
	
	CategoryDTO update(Integer id, CategoryDTO dto);
	
	void delete(Integer id);
}
