package com.be.pilot_project.security;

import com.be.pilot_project.exception.ApiErrorResponse;
import com.be.pilot_project.utils.AppConstants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
	
	@Override
	public void commence(
			HttpServletRequest request,
			HttpServletResponse response,
			AuthenticationException authException)
			throws IOException {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json;charset=UTF-8");
		
		ApiErrorResponse apiErrorResponse =
				ApiErrorResponse.builder()
						.status(HttpStatus.UNAUTHORIZED.value())
						.error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
						.code("UNAUTHORIZED")
						.message(AppConstants.UNAUTHENTICATED)
						.timestamp(LocalDateTime.now())
						.build();
		
		new ObjectMapper().writeValue(response.getWriter(), apiErrorResponse);
		response.flushBuffer();
	}
}
