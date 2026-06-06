package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.request.SearchProductRequest;
import com.be.api_pilot.dto.request.UpdateProductRequest;
import com.be.api_pilot.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IProductService {
	Page<ProductResponse> search(SearchProductRequest request, Pageable pageable);
	Page<ProductResponse> getAll(Pageable pageable);
<<<<<<< HEAD
	Page<ProductResponse> getAllIsActive(Pageable pageable);
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	ProductResponse getById(Integer id);
	Boolean getByBrandId(Integer id);
	ProductResponse create(CreateProductRequest request);
	ProductResponse update(Integer id, UpdateProductRequest request);
	Boolean delete(Integer id);
}
