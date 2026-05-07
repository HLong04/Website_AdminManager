package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.ProductAttributeDTO;
import com.be.pilot_project.dto.ProductDTO;
import com.be.pilot_project.dto.ProductPhotoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface IProductService {
	// Đọc
	Page<ProductDTO> getAll(Pageable pageable);
	
	Page<ProductDTO> search(
			String keyword,
			Integer categoryId,
			Integer supplierId,
			BigDecimal minPrice,
			BigDecimal maxPrice,
			Boolean isSelling,
			Pageable pageable);
	
	ProductDTO getById(Integer id);
	
	ProductDTO getDetail(Integer id);
	
	ProductDTO create(ProductDTO dto);
	
	ProductDTO update(Integer id, ProductDTO dto);
	
	void delete(Integer id);
	
	void toggleSelling(Integer id);
	
	// Photos
	ProductPhotoDTO addPhoto(Integer productId, ProductPhotoDTO dto);
	
	void deletePhoto(Long photoId);
	
	void togglePhotoVisibility(Long photoId);
	
	// Attributes
	ProductAttributeDTO addAttribute(Integer productId, ProductAttributeDTO dto);
	
	ProductAttributeDTO updateAttribute(Long attributeId, ProductAttributeDTO dto);
	
	void deleteAttribute(Long attributeId);
}
