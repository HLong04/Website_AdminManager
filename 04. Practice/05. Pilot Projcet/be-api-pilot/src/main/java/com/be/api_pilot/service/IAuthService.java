package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.*;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface IAuthService {
	LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException;
	AccountResponse create(CreateAccountRequest request);
	AccountResponse update(Integer id, UpdateAccountRequest request);
	AccountResponse changePassword(Integer id, ChangePasswordAccountRequest request);
	AccountResponse getMyInfo();
	void logout(String token) throws ParseException;
	AuthenticationResponse refresh(RefreshRequest request) throws ParseException, JOSEException;
}
