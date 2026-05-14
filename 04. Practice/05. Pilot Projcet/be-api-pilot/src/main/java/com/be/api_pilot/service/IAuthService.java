package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.LoginRequest;
import com.be.api_pilot.dto.response.LoginResponse;
import com.nimbusds.jose.JOSEException;

public interface IAuthService {
	LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException;
}
