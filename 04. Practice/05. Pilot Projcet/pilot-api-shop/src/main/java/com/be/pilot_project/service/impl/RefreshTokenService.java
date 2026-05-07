package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.RefreshToken;
import com.be.pilot_project.exception.UnauthorizedException;
import com.be.pilot_project.repository.RefreshTokenRepository;
import com.be.pilot_project.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
	
	private final RefreshTokenRepository refreshTokenRepository;
	private final JwtUtil jwtUtil;
	
	// Tạo Refresh Token — lưu DB
	// RefreshTokenService.java
	public String generateRefreshToken(String username, String role) {
		String token = UUID.randomUUID().toString();
		
		RefreshToken refreshToken = RefreshToken.builder()
				.token(token)
				.username(username)   // ← lưu thêm
				.role(role)           // ← lưu thêm
				.expiryDate(Instant.now().plus(7, ChronoUnit.DAYS))
				.isRevoked(false)
				.createdAt(Instant.now())
				.build();
		
		refreshTokenRepository.save(refreshToken);
		return token;
	}
	
	// Service tự lo toàn bộ, không cần params thừa
	public String refresh(String refreshToken) {
		RefreshToken token = refreshTokenRepository
				.findByToken(refreshToken)
				.orElseThrow(() -> new UnauthorizedException("Refresh token không hợp lệ"));
		
		if (Boolean.TRUE.equals(token.getIsRevoked())) {
			throw new UnauthorizedException("Refresh token đã bị thu hồi");
		}
		
		if (token.getExpiryDate().isBefore(Instant.now())) {
			refreshTokenRepository.delete(token);
			throw new UnauthorizedException("Refresh token đã hết hạn");
		}
		
		// Tự lấy từ DB, không cần controller truyền vào
		return jwtUtil.generateToken(token.getUsername(), token.getRole());
	}
	
}
