package com.be.api_pilot.security;

import com.be.api_pilot.entity.Account;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
	
	@Value("${jwt.secretKey}")
	private String secretKey;
	
	public String generateToken(Account account) throws JOSEException {
		JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
		JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
				.subject(account.getEmail())
				.jwtID(UUID.randomUUID().toString())
				.issueTime(new Date())
				.expirationTime(new Date(Instant.now().plus(1, ChronoUnit.HOURS).toEpochMilli()))
				.claim("role", account.getRole())
				.build();
		
		Payload payload = new Payload(jwtClaimsSet.toJSONObject());
		JWSObject jwsObject = new JWSObject(header, payload);
		jwsObject.sign(new MACSigner(secretKey.getBytes()));
		return jwsObject.serialize();
	}
}
