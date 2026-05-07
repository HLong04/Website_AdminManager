package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.CategoryDTO;
import com.be.pilot_project.service.interfaces.ICategoryService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {
	
	private final ICategoryService categoryService;
	
	/**
	 * Lấy danh sách tất cả danh mục, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @param sort sắp xếp theo field (mặc định categoryName)
	 * @return danh sách danh mục phân trang
	 */
	@GetMapping
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<Page<CategoryDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(defaultValue = "categoryName") String sort) {
		Pageable pageable = PageRequest.of(page - 1, size, Sort.by(sort));
		return ResponseEntity.ok(categoryService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm danh mục theo tên, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 1)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách danh mục phân trang
	 */
	@GetMapping("/search")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<Page<CategoryDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(categoryService.searchByName(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 danh mục theo ID.
	 *
	 * @param id ID danh mục
	 * @return CategoryDTO
	 */
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<CategoryDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(categoryService.getById(id));
	}
	
	/**
	 * Tạo mới danh mục.
	 *
	 * @param dto thông tin danh mục cần tạo
	 * @return CategoryDTO vừa tạo, status 201
	 */
	@PostMapping
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin danh mục.
	 *
	 * @param id  ID danh mục cần cập nhật
	 * @param dto thông tin mới
	 * @return CategoryDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<CategoryDTO> update(
			@PathVariable Integer id, @Valid @RequestBody CategoryDTO dto) {
		return ResponseEntity.ok(categoryService.update(id, dto));
	}
	
	/**
	 * Xóa danh mục theo ID.
	 *
	 * @param id ID danh mục cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		categoryService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
