package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.*;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.be.api_pilot.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	@Autowired
	private IAuthService authService;

	@PostMapping("log-in")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) throws JOSEException {
		LoginResponse accountResponse = authService.authenticate(request);
		return ResponseEntity.ok(accountResponse);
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
