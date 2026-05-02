package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.VoucherDTO;
import com.be.pilot_project.service.interfaces.IVoucherService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/vouchers")
@RequiredArgsConstructor
public class VoucherController {
	
	private final IVoucherService voucherService;
	
	/**
	 * Lấy danh sách tất cả voucher, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách voucher phân trang
	 */
	@GetMapping
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<VoucherDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(voucherService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm voucher theo mã, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 1)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách voucher phân trang
	 */
	@GetMapping("/search")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<VoucherDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(voucherService.searchByCode(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 voucher theo ID.
	 *
	 * @param id ID voucher
	 * @return VoucherDTO
	 */
	@GetMapping("/{id}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<VoucherDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(voucherService.getById(id));
	}
	
	/**
	 * Tạo mới voucher.
	 *
	 * @param dto thông tin voucher cần tạo
	 * @return VoucherDTO vừa tạo, status 201
	 */
	@PostMapping
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<VoucherDTO> create(@RequestBody VoucherDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(voucherService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin voucher.
	 *
	 * @param id  ID voucher cần cập nhật
	 * @param dto thông tin mới
	 * @return VoucherDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<VoucherDTO> update(
			@PathVariable Integer id,
			@RequestBody VoucherDTO dto) {
		return ResponseEntity.ok(voucherService.update(id, dto));
	}
	
	/**
	 * Xóa voucher theo ID.
	 *
	 * @param id ID voucher cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		voucherService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	/**
	 * Kích hoạt voucher.
	 *
	 * @param id ID voucher
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/activate")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> activate(@PathVariable Integer id) {
		voucherService.activate(id);
		return ResponseEntity.ok().build();
	}
	
	/**
	 * Vô hiệu hóa voucher.
	 *
	 * @param id ID voucher
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/deactivate")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deactivate(@PathVariable Integer id) {
		voucherService.deactivate(id);
		return ResponseEntity.ok().build();
	}
}