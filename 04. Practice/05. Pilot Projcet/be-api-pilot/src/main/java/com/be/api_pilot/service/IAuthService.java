package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.*;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.dto.response.AuthenticationResponse;
import com.be.api_pilot.dto.response.LoginResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface IAuthService {
	LoginResponse authenticate(LoginRequest loginRequest) throws JOSEException;
	void logout(String token) throws ParseException;
<<<<<<< HEAD
	AccountResponse getMyInfo();
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	AuthenticationResponse refresh(RefreshRequest request) throws ParseException, JOSEException;
}
