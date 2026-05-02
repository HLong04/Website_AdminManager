package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.service.interfaces.ICustomerService;
import com.be.pilot_project.utils.FormChangePassword;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/customers")
@RequiredArgsConstructor
class CustomerController {
	
	private final ICustomerService customerService;
	
	/**
	 * Xem profile của chính mình
	 */
	@GetMapping("/{id}")
	public ResponseEntity<CustomerDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(customerService.getById(id));
	}
	
	/**
	 * Cập nhật profile của chính mình
	 */
	@PutMapping("/{id}")
	public ResponseEntity<CustomerDTO> update(
			@PathVariable Integer id,
			@RequestBody CustomerDTO dto) {
		return ResponseEntity.ok(customerService.update(id, dto));
	}
	
	/**
	 * Đổi mật khẩu
	 */
	@PatchMapping("/{id}/change-password")
	public ResponseEntity<Void> changePassword(
			@PathVariable Integer id,
			@RequestBody FormChangePassword form) {
		customerService.changePassword(id, form);
		return ResponseEntity.ok().build();
	}
}