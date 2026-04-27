package com.be.pilot_project.controller;

import com.be.pilot_project.dto.VoucherDTO;
import com.be.pilot_project.entity.Voucher;
import com.be.pilot_project.mapper.VoucherMapper; // Giả định bạn đã tạo file này giống các bảng trước
import com.be.pilot_project.service.interfaces.IVoucherService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/vouchers")
@CrossOrigin("*")
public class VoucherController {
	
	@Autowired
	private IVoucherService voucherService;
	
	@Autowired
	private VoucherMapper voucherMapper;
	
	@GetMapping
	public ResponseEntity<Page<VoucherDTO>> getVouchers(
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size
	) {
		Page<Voucher> voucherPage = voucherService.searchVouchers(keyword, page, size);
		return ResponseEntity.ok(voucherPage.map(voucherMapper::toDto));
	}
	
	@GetMapping("/active")
	public ResponseEntity<Page<VoucherDTO>> getActiveVouchers(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size
	) {
		Page<Voucher> voucherPage = voucherService.getActiveVouchers(page, size);
		return ResponseEntity.ok(voucherPage.map(voucherMapper::toDto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<VoucherDTO> getVoucherById(@PathVariable Integer id) {
		Voucher voucher = voucherService.getVoucherById(id);
		return ResponseEntity.ok(voucherMapper.toDto(voucher));
	}
	
	@PostMapping
	public ResponseEntity<VoucherDTO> createVoucher(@Valid @RequestBody VoucherDTO dto) {
		Voucher entity = voucherMapper.toEntity(dto);
		Voucher savedVoucher = voucherService.createVoucher(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(voucherMapper.toDto(savedVoucher));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<VoucherDTO> updateVoucher(
			@PathVariable Integer id,
			@Valid @RequestBody VoucherDTO dto) {
		Voucher entity = voucherMapper.toEntity(dto);
		Voucher updatedVoucher = voucherService.updateVoucher(id, entity);
		return ResponseEntity.ok(voucherMapper.toDto(updatedVoucher));
	}
	
	@PatchMapping("/{id}/toggle-active")
	public ResponseEntity<String> toggleActiveStatus(@PathVariable Integer id) {
		voucherService.toggleActiveStatus(id);
		return ResponseEntity.ok("Đã thay đổi trạng thái kích hoạt của Voucher!");
	}
	
	@GetMapping("/validate/{code}")
	public ResponseEntity<VoucherDTO> validateVoucher(@PathVariable String code) {
		Voucher validVoucher = voucherService.validateAndGetVoucher(code);
		return ResponseEntity.ok(voucherMapper.toDto(validVoucher));
	}
}