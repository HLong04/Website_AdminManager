package com.be.pilot_project.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ApiErrorResponse {
	private final int status;
	private final String error;
	private final String code;
	private final String message;
	private final LocalDateTime timestamp;
}
