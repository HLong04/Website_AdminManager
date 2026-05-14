package com.be.api_pilot.exception;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
public class AppException extends RuntimeException {
	private final HttpStatus status;
	private final String code;
	
	public AppException(ErrorCode errorCode) {
		super(errorCode.getMessage());
		this.status = errorCode.getStatus();
		this.code = errorCode.getCode();
	}
}
