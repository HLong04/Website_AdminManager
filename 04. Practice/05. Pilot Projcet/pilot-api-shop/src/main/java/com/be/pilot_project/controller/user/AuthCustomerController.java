package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.AuthenticationDTO;
import com.be.pilot_project.exception.ApiErrorResponse;
import com.be.pilot_project.exception.UnauthorizedException;
import com.be.pilot_project.security.impl.AuthenticationCustomerServiceImpl;
import com.be.pilot_project.service.impl.AuthService;
import com.be.pilot_project.utils.AppConstants;
import com.be.pilot_project.utils.FormChangePassword;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthCustomerController {
	
	private final AuthenticationCustomerServiceImpl customerService;
	private final AuthService authService;
	
	// Login cho Customer
	@PostMapping("/auth/user/login")
	public ResponseEntity<AuthenticationDTO> customerLogin(
			@RequestBody AuthenticationDTO authenticationDTO) {
		
		AuthenticationDTO result =
				customerService.AuthorizeCustomer(
						authenticationDTO.getUsername(), authenticationDTO.getPassword());
		
		if (!Boolean.TRUE.equals(result.getAuthenticated())) {
			throw new UnauthorizedException(AppConstants.UNAUTHORIZED);
		}
		
		return ResponseEntity.ok(result);
	}
	
	@PatchMapping("/user/{id}/change-password")
	public ResponseEntity<Map<String, Object>> changePassword(
			@PathVariable Integer id, @RequestBody FormChangePassword form) {
		try {
			customerService.ChangePassword(id, form);
			return ResponseEntity.ok(Map.of("success", true, "message", "Đổi mật khẩu thành công"));
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
		}
	}
	
	@PostMapping("/auth/user/logout")
	public ResponseEntity<ApiErrorResponse> logout(HttpServletRequest request) {
		String header = request.getHeader("Authorization");
		
		if (header == null || !header.startsWith("Bearer ")) {
			throw new UnauthorizedException("Không tìm thấy token");
		}
		
		authService.logout(header.substring(7));
		return ResponseEntity.ok(
				ApiErrorResponse.builder()
						.status(HttpStatus.OK.value())
						.code("SUCCESS")
						.message("Đăng xuất thành công")
						.timestamp(LocalDateTime.now())
						.build());
	}
}
