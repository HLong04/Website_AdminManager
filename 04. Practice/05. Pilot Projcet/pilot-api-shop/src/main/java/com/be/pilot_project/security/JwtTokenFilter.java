package com.be.pilot_project.security;

import com.be.pilot_project.exception.ApiErrorResponse;
import com.be.pilot_project.service.impl.TokenBlacklistService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends OncePerRequestFilter {
	
	private final TokenBlacklistService blacklistService;
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		
		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);
			
			// Token đã bị blacklist → 401
			if (blacklistService.isBlacklisted(token)) {
				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
				response.setContentType("application/json;charset=UTF-8");
				ApiErrorResponse error =
						ApiErrorResponse.builder()
								.status(HttpStatus.UNAUTHORIZED.value())
								.error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
								.code("UNAUTHORIZED")
								.message("Token đã hết hiệu lực, vui lòng đăng nhập lại")
								.timestamp(LocalDateTime.now())
								.build();
				new ObjectMapper().writeValue(response.getWriter(), error);
				return;
			}
		}
		chain.doFilter(request, response);
	}
}
