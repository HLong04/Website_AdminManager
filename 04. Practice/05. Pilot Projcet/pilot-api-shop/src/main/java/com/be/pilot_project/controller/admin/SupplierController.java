package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.SupplierDTO;
import com.be.pilot_project.service.interfaces.ISupplierService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/suppliers")
@RequiredArgsConstructor
public class SupplierController {
	
	private final ISupplierService supplierService;
	
	/**
	 * Lấy danh sách tất cả nhà cung cấp, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @param sort sắp xếp theo field (mặc định supplierName)
	 * @return danh sách nhà cung cấp phân trang
	 */
	@GetMapping
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<SupplierDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(defaultValue = "supplierName") String sort) {
		Pageable pageable = PageRequest.of(page - 1, size, Sort.by(sort));
		return ResponseEntity.ok(supplierService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm nhà cung cấp theo tên, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 1)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách nhà cung cấp phân trang
	 */
	@GetMapping("/search")
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<SupplierDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(supplierService.searchByName(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 nhà cung cấp theo ID.
	 *
	 * @param id ID nhà cung cấp
	 * @return SupplierDTO
	 */
	@GetMapping("/{id}")
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<SupplierDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(supplierService.getById(id));
	}
	
	/**
	 * Tạo mới nhà cung cấp.
	 *
	 * @param dto thông tin nhà cung cấp cần tạo
	 * @return SupplierDTO vừa tạo, status 201
	 */
	@PostMapping
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<SupplierDTO> create(@Valid @RequestBody SupplierDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(supplierService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin nhà cung cấp.
	 *
	 * @param id  ID nhà cung cấp cần cập nhật
	 * @param dto thông tin mới
	 * @return SupplierDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<SupplierDTO> update(
			@PathVariable Integer id,
			@Valid @RequestBody SupplierDTO dto) {
		return ResponseEntity.ok(supplierService.update(id, dto));
	}
	
	/**
	 * Xóa nhà cung cấp theo ID.
	 *
	 * @param id ID nhà cung cấp cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		supplierService.delete(id);
		return ResponseEntity.noContent().build();
	}
}