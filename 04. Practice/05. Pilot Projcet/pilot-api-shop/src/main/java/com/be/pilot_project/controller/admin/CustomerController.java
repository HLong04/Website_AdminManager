package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.service.interfaces.ICustomerService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/customers")
@RequiredArgsConstructor
public class CustomerController {
	
	private final ICustomerService customerService;
	
	/**
	 * Lấy danh sách tất cả khách hàng, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách khách hàng phân trang
	 */
	@GetMapping
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<CustomerDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(customerService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm khách hàng theo tên, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 1)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách khách hàng phân trang
	 */
	@GetMapping("/search")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<CustomerDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(customerService.searchByName(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 khách hàng theo ID.
	 *
	 * @param id ID khách hàng
	 * @return CustomerDTO
	 */
	@GetMapping("/{id}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<CustomerDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(customerService.getById(id));
	}
	
	/**
	 * Lấy danh sách khách hàng theo trạng thái khóa.
	 *
	 * @param isLocked trạng thái khóa
	 * @return danh sách khách hàng
	 */
	@GetMapping("/locked")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<List<CustomerDTO>> getByLockedStatus(
			@RequestParam boolean isLocked) {
		return ResponseEntity.ok(customerService.getByLockedStatus(isLocked));
	}
	
	/**
	 * Tạo mới khách hàng.
	 *
	 * @param dto thông tin khách hàng cần tạo
	 * @return CustomerDTO vừa tạo, status 201
	 */
	@PostMapping
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<CustomerDTO> create(@RequestBody CustomerDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(customerService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin khách hàng.
	 *
	 * @param id  ID khách hàng cần cập nhật
	 * @param dto thông tin mới
	 * @return CustomerDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<CustomerDTO> update(
			@PathVariable Integer id,
			@RequestBody CustomerDTO dto) {
		return ResponseEntity.ok(customerService.update(id, dto));
	}
	
	/**
	 * Xóa khách hàng theo ID.
	 *
	 * @param id ID khách hàng cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		customerService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	/**
	 * Khóa tài khoản khách hàng.
	 *
	 * @param id ID khách hàng
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/lock")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> lock(@PathVariable Integer id) {
		customerService.lockAccount(id);
		return ResponseEntity.ok().build();
	}
	
	/**
	 * Mở khóa tài khoản khách hàng.
	 *
	 * @param id ID khách hàng
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/unlock")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> unlock(@PathVariable Integer id) {
		customerService.unlockAccount(id);
		return ResponseEntity.ok().build();
	}
}