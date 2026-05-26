package com.be.api_pilot.security;

import com.be.api_pilot.repository.InvalidatedTokenRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import javax.crypto.spec.SecretKeySpec;

@Slf4j
@Component
public class CustomJwtDecoder implements JwtDecoder {
	@Value("${jwt.secretKey}")
	private String secretKey;

	@Autowired
	private InvalidatedTokenRepository invalidatedTokenRepository;

	private NimbusJwtDecoder nimbusJwtDecoder;

	@Override
	public Jwt decode(String token) throws JwtException {
		if (nimbusJwtDecoder == null) {
			SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes(), "HmacSHA512");
			nimbusJwtDecoder = NimbusJwtDecoder
					.withSecretKey(secretKeySpec)
					.macAlgorithm(MacAlgorithm.HS512)
					.build();
		}
		Jwt jwt = nimbusJwtDecoder.decode(token);

		String jwtId = jwt.getId();
		if (invalidatedTokenRepository.existsById(jwtId)) {
			throw new JwtException("Token đã bị logout");
		}
		return jwt;
	}
}
