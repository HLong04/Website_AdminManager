package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.LoginRequest;
import com.be.api_pilot.dto.request.RefreshRequest;
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface IAuthService {
	LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException;
	
	void logout(String token) throws ParseException;
	
	AuthenticationResponse refresh(RefreshRequest request) throws ParseException, JOSEException;
}
