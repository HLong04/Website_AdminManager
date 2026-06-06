package com.be.api_pilot.exception;

import com.be.api_pilot.dto.response.ApiResponse;
import com.nimbusds.jose.JOSEException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AppException.class)
	public ResponseEntity<ApiResponse> handleAppException(AppException ex) {
		return build(ex.getStatus(), ex.getCode(), ex.getMessage());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse> handleUnknown(Exception ex) {
		return build(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", "Lỗi hệ thống!" + ex.getMessage());
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ApiResponse> handleAccessDenied(AccessDeniedException ex) {
		return build(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", "Bạn chưa được cấp quyền");
	}

	@ExceptionHandler(JOSEException.class)
	public ResponseEntity<ApiResponse> handleJOSEException(JOSEException ex) {
		return build(HttpStatus.INTERNAL_SERVER_ERROR, "TOKEN_ERROR", "Lỗi tạo token: " + ex.getMessage());
	}

	private ResponseEntity<ApiResponse> build(HttpStatus status, String code, String message) {
		ApiResponse response = new ApiResponse(
				status.value(), status.getReasonPhrase(), code, message, LocalDateTime.now()
		);
		return ResponseEntity.status(status).body(response);
	}
}