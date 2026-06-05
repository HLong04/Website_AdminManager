package com.be.api_pilot.controller;

import com.be.api_pilot.dto.response.DashboardSummaryResponse;
import com.be.api_pilot.repository.BrandRepository;
import com.be.api_pilot.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/dashboard")
public class DashboardController {
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private ProductRepository productRepository;

	@GetMapping("/summary")
	public ResponseEntity<DashboardSummaryResponse> getDashboardSummary(){
		long totalProduct = productRepository.count();
		long totalBrand = brandRepository.count();
		DashboardSummaryResponse summary = new DashboardSummaryResponse(totalProduct, totalBrand);
<<<<<<< HEAD
		return ResponseEntity.ok(summary);
	}

	@GetMapping("/summary-admin")
	public ResponseEntity<DashboardSummaryResponse> getDashboardSummaryIsAdmin(){
		long totalProduct = productRepository.countByIsActiveTrue();
		long totalBrand = brandRepository.countByStatusTrue();
		DashboardSummaryResponse summary = new DashboardSummaryResponse(totalProduct, totalBrand);
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
		return ResponseEntity.ok(summary);
	}
}
