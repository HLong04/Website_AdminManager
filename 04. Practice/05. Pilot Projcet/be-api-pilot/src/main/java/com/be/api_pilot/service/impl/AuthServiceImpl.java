package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.LoginRequest;
import com.be.api_pilot.dto.response.LoginResponse;
import com.be.api_pilot.entity.Account;
import com.be.api_pilot.exception.AppException;
import com.be.api_pilot.exception.ErrorCode;
import com.be.api_pilot.repository.AccountRepository;
import com.be.api_pilot.security.JwtService;
import com.be.api_pilot.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements IAuthService {
	@Autowired
	private AccountRepository accountRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtService jwtService;
	
	@Override
	public LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException {
		Account account = accountRepository.findByEmail(loginRequest.getUsername()).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		if (!account.getIsActive()) {
			throw new AppException(ErrorCode.ACCOUNT_LOCKED);
		}
		
		if (!passwordEncoder.matches(loginRequest.getPassword(), account.getPassword())) {
			throw new AppException(ErrorCode.OLD_PASSWORD_INCORRECT);
		}
		String token = jwtService.generateToken(account);
		return new LoginResponse(token, account.getEmail(), account.getRole().name(), account.getAccountID());
	}
}
