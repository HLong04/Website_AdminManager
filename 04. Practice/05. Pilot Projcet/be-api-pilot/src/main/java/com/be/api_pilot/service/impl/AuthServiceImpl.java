package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.*;
import com.be.api_pilot.dto.response.AccountResponse;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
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
	private AccountMapper accountMapper;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private InvalidatedTokenRepository invalidatedTokenRepository;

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
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse create(CreateAccountRequest request) {
		Account account = accountMapper.toEntity(request);
		if (accountRepository.existsByEmail(account.getEmail()))
			throw new AppException(ErrorCode.EMAIL_EXIST);
		account.setPassword(passwordEncoder.encode(request.getPassword()));
		account.setRole(Role.USER);
		return accountMapper.toResponse(accountRepository.save(account));
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse update(Integer id, UpdateAccountRequest request) {
		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		if (!account.getEmail().equals(request.getEmail())
			&& accountRepository.existsByEmail(request.getEmail()))
			throw new AppException(ErrorCode.EMAIL_EXIST);

		account.setAccountName(request.getAccountName());
		account.setContactName(request.getContactName());
		account.setEmail(request.getEmail());
		account.setAddress(request.getAddress());
		account.setPhone(request.getPhone());
		account.setRole(request.getRole());
		account.setIsActive(request.getIsActive());

		return accountMapper.toResponse(accountRepository.save(account));
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse changePassword(Integer id, ChangePasswordAccountRequest request) {
		Account account = accountRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

		if (!passwordEncoder.matches(request.getOldPassword(), account.getPassword()))
			throw new AppException(ErrorCode.OLD_PASSWORD_INCORRECT);

		if (!request.getNewPassword().equals(request.getConfirmPassword()))
			throw new AppException(ErrorCode.PASSWORD_NOT_MATCH);

		account.setPassword(passwordEncoder.encode(request.getNewPassword()));
		return accountMapper.toResponse(accountRepository.save(account));
	}
	
	@Override
	public AccountResponse getMyInfo() {
		var context = SecurityContextHolder.getContext();
		String name = context.getAuthentication().getName();
		Account account = accountRepository.findByEmail(name).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		return accountMapper.toResponse(account);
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
