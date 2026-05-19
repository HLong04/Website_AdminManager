package com.be.api_pilot.controller;

import com.be.api_pilot.dto.response.DashboardSummaryResponse;
import com.be.api_pilot.enums.Role;
import com.be.api_pilot.repository.AccountRepository;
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
	private AccountRepository accountRepository;
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private ProductRepository productRepository;
	
	@GetMapping("/summary")
	public ResponseEntity<DashboardSummaryResponse> getDashboardSummary(){
		long totalAccount = accountRepository.countAccountByRole(Role.USER);
		long totalProduct = productRepository.count();
		long totalBrand = brandRepository.count();
		DashboardSummaryResponse summary = new DashboardSummaryResponse(totalProduct, totalAccount, totalBrand);
		
		return ResponseEntity.ok(summary);
	}
}
