package com.be.api_pilot.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse {
	private int status;
	private String error;
	private String code;
	private String message;
	private LocalDateTime timestamp;
}
