package com.be.pilot_project.controller;

import com.be.pilot_project.dto.SupplierDTO;
import com.be.pilot_project.entity.Supplier;
import com.be.pilot_project.mapper.SupplierMapper;
import com.be.pilot_project.service.interfaces.ISupplierService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/suppliers")
@CrossOrigin("*")
public class SupplierController {
	
	@Autowired
	private ISupplierService supplierService;
	
	@Autowired
	private SupplierMapper supplierMapper;
	
	@GetMapping
	public ResponseEntity<Page<SupplierDTO>> getSuppliers(
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size
	) {
		Page<Supplier> supplierPage = supplierService.searchSuppliers(keyword, page, size);
		return ResponseEntity.ok(supplierPage.map(supplierMapper::toDto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<SupplierDTO> getSupplierById(@PathVariable Integer id) {
		Supplier supplier = supplierService.getSupplierById(id);
		return ResponseEntity.ok(supplierMapper.toDto(supplier));
	}
	
	@PostMapping
	public ResponseEntity<SupplierDTO> createSupplier(@Valid @RequestBody SupplierDTO dto) {
		Supplier entity = supplierMapper.toEntity(dto);
		Supplier savedSupplier = supplierService.createSupplier(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(supplierMapper.toDto(savedSupplier));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<SupplierDTO> updateSupplier(
			@PathVariable Integer id,
			@Valid @RequestBody SupplierDTO dto) {
		Supplier entity = supplierMapper.toEntity(dto);
		Supplier updatedSupplier = supplierService.updateSupplier(id, entity);
		return ResponseEntity.ok(supplierMapper.toDto(updatedSupplier));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteSupplier(@PathVariable Integer id) {
		boolean isDeleted = supplierService.deleteSupplier(id);
		if (isDeleted) {
			return ResponseEntity.ok("Xóa Nhà cung cấp thành công!");
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("Không thể xóa: Nhà cung cấp này đang cung cấp sản phẩm cho hệ thống!");
		}
	}
}