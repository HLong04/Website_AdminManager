package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.CreateBrandRequest;
import com.be.api_pilot.dto.request.UpdateBrandRequest;
import com.be.api_pilot.dto.response.BrandResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IBrandService {
	Page<BrandResponse> search(String brandName, Pageable pageable);
	Page<BrandResponse> getAll(Pageable pageable);
<<<<<<< HEAD
	Page<BrandResponse> getAllByStatus(Pageable pageable);
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	Page<BrandResponse> getAllBrandSortId(Pageable pageable);
	BrandResponse getById(Integer brandId);
	BrandResponse create(CreateBrandRequest request);
	BrandResponse update(Integer brandId, UpdateBrandRequest request);
	Boolean delete(Integer brandId);
}
