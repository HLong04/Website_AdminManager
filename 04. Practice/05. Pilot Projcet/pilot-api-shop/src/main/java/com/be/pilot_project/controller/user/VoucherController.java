package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.VoucherDTO;
import com.be.pilot_project.service.interfaces.IVoucherService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/vouchers")
@RequiredArgsConstructor
public class VoucherController {
	
	private final IVoucherService voucherService;
	
	/**
	 * Xem danh sách voucher đang active để chọn khi checkout.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách voucher active phân trang
	 */
	@GetMapping
	public ResponseEntity<Page<VoucherDTO>> getActive(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(voucherService.getActive(pageable));
	}
	
	/**
	 * Xem chi tiết 1 voucher theo mã.
	 *
	 * @param code mã voucher
	 * @return VoucherDTO
	 */
	@GetMapping("/{code}")
	public ResponseEntity<VoucherDTO> getByCode(@PathVariable String code) {
		return ResponseEntity.ok(voucherService.getByCode(code));
	}
	
	/**
	 * Áp mã voucher tại checkout.
	 *
	 * @param code mã voucher cần áp
	 * @return VoucherDTO sau khi áp thành công
	 */
	@PostMapping("/apply")
	public ResponseEntity<VoucherDTO> apply(@RequestParam String code) {
		return ResponseEntity.ok(voucherService.apply(code));
	}
}
