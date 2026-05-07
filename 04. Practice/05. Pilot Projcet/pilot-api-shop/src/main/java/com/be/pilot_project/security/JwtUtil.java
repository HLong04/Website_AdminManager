package com.be.pilot_project.security;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {
	
	@Value("${jwt.secret}")
	private String secret;
	
	public String generateToken(String username, String roles) {
		try {
			JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
			JWTClaimsSet claims =
					new JWTClaimsSet.Builder()
							.subject(username)
							.claim("roles", roles)
							.issueTime(new Date())
							.expirationTime(new Date(Instant.now().plus(1, ChronoUnit.HOURS).toEpochMilli()))
							.jwtID(UUID.randomUUID().toString())
							.build();
			
			JWSObject jwsObject = new JWSObject(header, new Payload(claims.toJSONObject()));
			jwsObject.sign(new MACSigner(secret.getBytes()));
			return jwsObject.serialize();
			
		} catch (JOSEException e) {
			throw new RuntimeException("Tạo token thất bại: " + e.getMessage());
		}
	}
	
	// Giải mã token — lấy username
	public String extractUsername(String token) {
		try {
			JWSObject jwsObject = JWSObject.parse(token);
			return jwsObject.getPayload().toJSONObject().get("sub").toString();
		} catch (ParseException e) {
			throw new RuntimeException("Token không hợp lệ");
		}
	}
	
	// Kiểm tra token còn hạn không
	public boolean isTokenValid(String token) {
		try {
			JWSObject jwsObject = JWSObject.parse(token);
			JWSVerifier verifier = new MACVerifier(secret.getBytes());
			
			if (!jwsObject.verify(verifier)) return false;
			
			Date expiration =
					new Date(((Number) jwsObject.getPayload().toJSONObject().get("exp")).longValue() * 1000);
			return expiration.after(new Date());
			
		} catch (Exception e) {
			return false;
		}
	}
	
	// Refresh token
	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	public String extractRole(String token) {
		return extractClaims(token).get("role", String.class);
	}
	
	public Claims extractClaims(String token) {
		return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
	}
}
