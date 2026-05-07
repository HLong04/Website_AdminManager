package com.be.pilot_project.exception;

import com.be.pilot_project.utils.AppConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiErrorResponse> handleRuntimeException(RuntimeException ex) {
		return build(HttpStatus.BAD_REQUEST, AppConstants.USER_NOT_EXIST, ex.getMessage());
	}
	
	@ExceptionHandler(AppException.class)
	public ResponseEntity<ApiErrorResponse> handleAppException(AppException ex) {
		return build(ex.getStatus(), ex.getCode(), ex.getMessage());
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
		return build(HttpStatus.BAD_REQUEST, AppConstants.BAD_REQUEST, ex.getMessage());
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
		String message =
				ex.getBindingResult().getAllErrors().isEmpty()
						? "Dữ liệu không hợp lệ"
						: ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
		return build(HttpStatus.BAD_REQUEST, AppConstants.VALIDATION_ERROR, message);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponse> handleUnknown(Exception ex) {
		return build(
				HttpStatus.INTERNAL_SERVER_ERROR, AppConstants.INTERNAL_SERVER_ERROR, ex.getMessage());
	}
	
	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(EntityNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Map.of("success", false, "message", ex.getMessage()));
	}
	
	private ResponseEntity<ApiErrorResponse> build(HttpStatus status, String code, String message) {
		ApiErrorResponse response =
				new ApiErrorResponse(
						status.value(), status.getReasonPhrase(), code, message, LocalDateTime.now());
		return ResponseEntity.status(status).body(response);
	}
}
