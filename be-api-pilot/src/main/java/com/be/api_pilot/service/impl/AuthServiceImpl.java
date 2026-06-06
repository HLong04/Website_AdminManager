package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.*;
<<<<<<< HEAD
import com.be.api_pilot.dto.response.AccountResponse;
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.be.api_pilot.entity.Account;
import com.be.api_pilot.entity.InvalidatedToken;
import com.be.api_pilot.entity.Role;
import com.be.api_pilot.exception.AppException;
import com.be.api_pilot.exception.ErrorCode;
import com.be.api_pilot.mapper.AccountMapper;
import com.be.api_pilot.repository.AccountRepository;
import com.be.api_pilot.repository.InvalidatedTokenRepository;
import com.be.api_pilot.service.JwtService;
import com.be.api_pilot.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.Date;

@Service
public class AuthServiceImpl implements IAuthService {
	@Autowired
	private AccountRepository accountRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private InvalidatedTokenRepository invalidatedTokenRepository;
<<<<<<< HEAD
	@Autowired
	private AccountMapper accountMapper;
	
=======

>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	@Override
	public LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException {
		Account account = accountRepository.findByEmail(loginRequest.getUsername()).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		if (!account.getIsActive())
			throw new AppException(ErrorCode.ACCOUNT_LOCKED);

		if (!passwordEncoder.matches(loginRequest.getPassword(), account.getPassword()))
			throw new AppException(ErrorCode.PASSWORD_INCORRECT);

		if (!account.getRole().equals(Role.ADMIN))
			throw new AppException(ErrorCode.UNAUTHORIZED);

		String accessToken = jwtService.generateToken(account, false);
		return new LoginResponse(accessToken, account.getEmail(), account.getRole().toString(), account.getAccountID());
	}

	@Override
	public void logout(String token) throws ParseException {
		SignedJWT signedJWT = SignedJWT.parse(token);
		String jwtId = signedJWT.getJWTClaimsSet().getJWTID();
		Date expiryTime = signedJWT.getJWTClaimsSet().getExpirationTime();
		InvalidatedToken invalidatedToken = InvalidatedToken.builder()
				.jwtId(jwtId)
				.expiryTime(expiryTime)
				.build();
		invalidatedTokenRepository.save(invalidatedToken);
	}

	@Override
	public AccountResponse getMyInfo() {
		var context = SecurityContextHolder.getContext();
		String name = context.getAuthentication().getName();
		Account account = accountRepository.findByEmail(name).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		return accountMapper.toResponse(account);
	}
	
	@Override
	public AuthenticationResponse refresh(RefreshRequest request) throws ParseException, JOSEException {
		SignedJWT signedJWT = SignedJWT.parse(request.getToken());
		String jwtId = signedJWT.getJWTClaimsSet().getJWTID();
		Date expiryTime = signedJWT.getJWTClaimsSet().getExpirationTime();

		if (expiryTime.before(new Date()))
			throw new AppException(ErrorCode.UNAUTHORIZED);

		if (invalidatedTokenRepository.existsById(jwtId))
			throw new AppException(ErrorCode.UNAUTHORIZED);

		InvalidatedToken invalidatedToken = InvalidatedToken.builder()
				.jwtId(jwtId)
				.expiryTime(expiryTime)
				.build();

		invalidatedTokenRepository.save(invalidatedToken);
		var email = signedJWT.getJWTClaimsSet().getSubject();
		var user = accountRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

		var token = jwtService.generateToken(user, false);
		var refreshToken = jwtService.generateToken(user, true);
		return AuthenticationResponse.builder()
				.token(token)
				.refreshToken(refreshToken)
				.build();
	}
}
