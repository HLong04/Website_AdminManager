package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.ChangePasswordAccountRequest;
import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.request.UpdateAccountRequest;
import com.be.api_pilot.dto.response.AccountResponse;

public interface IAccountService {
	AccountResponse create(CreateAccountRequest request);
	AccountResponse update(Integer id, UpdateAccountRequest request);
	AccountResponse changePassword(Integer id, ChangePasswordAccountRequest request);
	AccountResponse getMyInfo();
}
