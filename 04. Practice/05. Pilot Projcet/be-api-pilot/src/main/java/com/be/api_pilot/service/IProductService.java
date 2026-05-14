package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.request.UpdateProductRequest;
import com.be.api_pilot.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;


public interface IProductService {
	Page<ProductResponse> search(String productName, BigDecimal minPrice, BigDecimal maxPrice, Integer brandId, Pageable pageable);
	
	Page<ProductResponse> getAll(Pageable pageable);
	
	ProductResponse getById(Integer id);
	
	ProductResponse create(CreateProductRequest request);
	
	ProductResponse update(Integer id, UpdateProductRequest request);
	
	Boolean delete(Integer id);
}
