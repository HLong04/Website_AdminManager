package com.be.api_pilot.service;

import com.be.api_pilot.dto.request.ChangePasswordAccountRequest;
import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.request.UpdateAccountRequest;
import com.be.api_pilot.dto.response.AccountResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IAccountService {
	Page<AccountResponse> search(String keyword, Pageable pageable);
	Page<AccountResponse> getAll(Pageable pageable);
	AccountResponse getById(Integer id);
	AccountResponse create(CreateAccountRequest request);
	AccountResponse update(Integer id, UpdateAccountRequest request);
	Boolean delete(Integer id);
	AccountResponse changePassword(Integer id, ChangePasswordAccountRequest request);
	AccountResponse getMyInfo();
}
