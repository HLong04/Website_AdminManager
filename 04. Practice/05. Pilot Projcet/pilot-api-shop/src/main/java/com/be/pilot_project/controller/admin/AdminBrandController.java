package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.BrandDTO;
import com.be.pilot_project.service.interfaces.IBrandService;
import com.be.pilot_project.utils.AppConstants;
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
@RequestMapping("/api/admin/brands")
@RequiredArgsConstructor
public class AdminBrandController {
	
	private final IBrandService brandService;
	
	/**
	 * Lấy danh sách tất cả thương hiệu, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @param sort sắp xếp theo field (mặc định brandName)
	 * @return danh sách thương hiệu phân trang
	 */
	@GetMapping
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<Page<BrandDTO>> getAll(@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page, @RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size, @RequestParam(defaultValue = "brandName") String sort) {
		Pageable pageable = PageRequest.of(page - 1, size, Sort.by(sort));
		return ResponseEntity.ok(brandService.getAll(pageable));
	}
	
	/**
	 * Lấy thông tin 1 thương hiệu theo ID.
	 *
	 * @param id ID thương hiệu
	 * @return BrandDTO
	 */
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<BrandDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(brandService.getById(id));
	}
	
	/**
	 * Tạo mới thương hiệu.
	 *
	 * @param dto thông tin thương hiệu cần tạo
	 * @return BrandDTO vừa tạo, status 201
	 */
	@PostMapping
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<BrandDTO> create(@RequestBody BrandDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(brandService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin thương hiệu.
	 *
	 * @param id  ID thương hiệu cần cập nhật
	 * @param dto thông tin mới
	 * @return BrandDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<BrandDTO> update(@PathVariable Integer id, @RequestBody BrandDTO dto) {
		return ResponseEntity.ok(brandService.update(id, dto));
	}
	
	/**
	 * Kích hoạt thương hiệu.
	 *
	 * @param id ID thương hiệu
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/activate")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> activate(@PathVariable Integer id) {
		brandService.activate(id);
		return ResponseEntity.ok().build();
	}
	
	/**
	 * Vô hiệu hóa thương hiệu.
	 *
	 * @param id ID thương hiệu
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/deactivate")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> deactivate(@PathVariable Integer id) {
		brandService.deactivate(id);
		return ResponseEntity.ok().build();
	}
	
	/**
	 * Xóa cứng thương hiệu.
	 *
	 * @param id ID thương hiệu
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		brandService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
