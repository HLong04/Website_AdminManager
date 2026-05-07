package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.AuthenticationDTO;
import com.be.pilot_project.entity.RefreshToken;
import com.be.pilot_project.exception.ApiErrorResponse;
import com.be.pilot_project.exception.AppException;
import com.be.pilot_project.exception.UnauthorizedException;
import com.be.pilot_project.security.JwtUtil;
import com.be.pilot_project.security.impl.AuthenticationEmployeeServiceImpl;
import com.be.pilot_project.service.impl.AuthService;
import com.be.pilot_project.service.impl.RefreshTokenService;
import com.be.pilot_project.utils.AppConstants;
import com.be.pilot_project.utils.FormChangePassword;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthEmployeeController {
	
	private final AuthenticationEmployeeServiceImpl employeeService;
	private final AuthService authService;
	
		private final JwtUtil jwtUtil;
		private final RefreshTokenService refreshTokenService;
	
	@PostMapping("auth/employee/login")
	public ResponseEntity<AuthenticationDTO> employeeLogin(
			@RequestBody AuthenticationDTO authenticationDTO) {
		AuthenticationDTO result =
				employeeService.AuthorizeCustomer(
						authenticationDTO.getUsername(), authenticationDTO.getPassword());
		
		if (!Boolean.TRUE.equals(result.getAuthenticated())) {
			throw new UnauthorizedException(AppConstants.UNAUTHORIZED);
		}
		
		return ResponseEntity.ok(result);
	}
	
	@PreAuthorize("hasRole('Admin')")
	@PatchMapping("/admin/{id}/change-password")
	public ResponseEntity<Map<String, Object>> changePassword(
			@PathVariable Integer id, @RequestBody FormChangePassword form) {
		try {
			employeeService.ChangePassword(id, form);
			return ResponseEntity.ok(Map.of("success", true, "message", "Đổi mật khẩu thành công"));
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
		}
	}
	
	@PostMapping("/auth/employee/logout")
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
	
	@PostMapping("/auth/employee/refresh")
	public ResponseEntity<AuthenticationDTO> refresh(@RequestBody Map<String, String> body) {
		String refreshToken = body.get("refreshToken");
		
		// Chỉ gọi service, không xử lý gì thêm
		String newAccessToken = refreshTokenService.refresh(refreshToken);
		
		return ResponseEntity.ok(AuthenticationDTO.builder()
				.authenticated(true)
				.token(newAccessToken)
				.refreshToken(refreshToken)
				.build());
	}
}
