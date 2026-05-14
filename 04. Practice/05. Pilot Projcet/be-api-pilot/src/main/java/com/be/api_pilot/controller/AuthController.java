package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.LoginRequest;
import com.be.api_pilot.dto.response.LoginResponse;
import com.be.api_pilot.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/log-in")
public class AuthController {
	
	@Autowired
	private IAuthService authService;
	
	@PostMapping
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) throws JOSEException {
		LoginResponse accountResponse = authService.authenticate(request);
		return ResponseEntity.ok(accountResponse);
	}

}
