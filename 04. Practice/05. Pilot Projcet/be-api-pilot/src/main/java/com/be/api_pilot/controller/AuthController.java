package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.request.LoginRequest;
import com.be.api_pilot.dto.request.LogoutRequest;
import com.be.api_pilot.dto.request.RefreshRequest;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.be.api_pilot.service.IAccountService;
import com.be.api_pilot.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	
	@Autowired
	private IAuthService authService;
	@Autowired
	private IAccountService accountService;
	@Autowired
	private PathPatternRequestMatcher.Builder builder;
	
	@PostMapping("log-in")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) throws JOSEException {
		LoginResponse accountResponse = authService.authenticate(request);
		return ResponseEntity.ok(accountResponse);
	}
	
	@PostMapping("register")
	public ResponseEntity<AccountResponse> register(@RequestBody CreateAccountRequest request) {
		AccountResponse accountResponse = accountService.create(request);
		return ResponseEntity.ok(accountResponse);
	}
	
	@GetMapping("my-info")
	public ResponseEntity<AccountResponse> getMyInfo() {
		return ResponseEntity.ok(accountService.getMyInfo());
	}
	
	@PostMapping("log-out")
	public ResponseEntity<String> logout(@RequestBody LogoutRequest request) throws ParseException {
		authService.logout(request.getToken());
		return ResponseEntity.ok("Logout thành công");
	}
	
	@PostMapping("refresh")
	public ResponseEntity<AuthenticationResponse> refresh(@RequestBody RefreshRequest request) throws ParseException, JOSEException {
		return ResponseEntity.ok(authService.refresh(request));
	}
}
