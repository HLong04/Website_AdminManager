package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.ShipperDTO;
import com.be.pilot_project.entity.Shipper;
import com.be.pilot_project.mapper.ShipperMapper;
import com.be.pilot_project.service.interfaces.IShipperService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/shippers")
@RequiredArgsConstructor
public class ShipperController {
	
	private final IShipperService shipperService;
	
	/**
	 * Lấy danh sách tất cả shipper, có phân trang.
	 *
	 * @param page số trang (mặc định 0)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @param sort sắp xếp theo field (mặc định shipperName)
	 * @return danh sách shipper phân trang
	 */
	@GetMapping
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<ShipperDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(defaultValue = "shipperName") String sort) {
		Pageable pageable = PageRequest.of(page - 1, size, Sort.by(sort));
		return ResponseEntity.ok(shipperService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm shipper theo tên, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 0)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách shipper phân trang
	 */
	@GetMapping("/search")
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<ShipperDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(shipperService.searchByName(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 shipper theo ID.
	 *
	 * @param id ID shipper
	 * @return ShipperDTO
	 */
	@GetMapping("/{id}")
//	@PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ShipperDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(shipperService.getById(id));
	}
	
	/**
	 * Tạo mới shipper.
	 *
	 * @param dto thông tin shipper cần tạo
	 * @return ShipperDTO vừa tạo, status 201
	 */
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ShipperDTO> create(@Valid @RequestBody ShipperDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(shipperService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin shipper.
	 *
	 * @param id  ID shipper cần cập nhật
	 * @param dto thông tin mới
	 * @return ShipperDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ShipperDTO> update(
			@PathVariable Integer id,
			@Valid @RequestBody ShipperDTO dto) {
		return ResponseEntity.ok(shipperService.update(id, dto));
	}
	
	/**
	 * Xóa shipper theo ID.
	 *
	 * @param id ID shipper cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
//	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		shipperService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
