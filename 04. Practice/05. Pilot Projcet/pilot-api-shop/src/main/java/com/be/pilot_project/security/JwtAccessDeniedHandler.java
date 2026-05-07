package com.be.pilot_project.security;

import com.be.pilot_project.exception.ApiErrorResponse;
import com.be.pilot_project.utils.AppConstants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {
	
	@Override
	public void handle(
			HttpServletRequest request,
			HttpServletResponse response,
			org.springframework.security.access.AccessDeniedException accessDeniedException)
			throws IOException {
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		response.setContentType("application/json;charset=UTF-8");
		
		ApiErrorResponse apiErrorResponse =
				ApiErrorResponse.builder()
						.status(HttpStatus.FORBIDDEN.value())
						.error(HttpStatus.FORBIDDEN.getReasonPhrase())
						.code("FORBIDDEN")
						.message(AppConstants.UNAUTHORIZED)
						.timestamp(LocalDateTime.now())
						.build();
		
		new ObjectMapper().writeValue(response.getWriter(), apiErrorResponse);
		response.getWriter().flush();
	}
}
