package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.BrandDTO;
import com.be.pilot_project.dto.CategoryDTO;
import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.service.interfaces.IBrandService;
import com.be.pilot_project.service.interfaces.ICategoryService;
import com.be.pilot_project.service.interfaces.ICustomerService;
import com.be.pilot_project.utils.AppConstants;
import com.be.pilot_project.utils.FormChangePassword;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/brands")
@RequiredArgsConstructor
class BrandController {
	
	private final IBrandService brandService;
	
	/**
	 * Xem danh sách thương hiệu đang active
	 */
	@GetMapping
	public ResponseEntity<Page<BrandDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(defaultValue = "brandName") String sort) {
		Pageable pageable = PageRequest.of(page - 1, size, Sort.by(sort));
		return ResponseEntity.ok(brandService.getAll(pageable));
	}
	
	/**
	 * Xem chi tiết 1 thương hiệu
	 */
	@GetMapping("/{id}")
	public ResponseEntity<BrandDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(brandService.getById(id));
	}
}