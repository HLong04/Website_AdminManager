package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.ChangePasswordAccountRequest;
import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.request.UpdateAccountRequest;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.entity.Account;
import com.be.api_pilot.enums.Role;
import com.be.api_pilot.exception.AppException;
import com.be.api_pilot.exception.ErrorCode;
import com.be.api_pilot.mapper.AccountMapper;
import com.be.api_pilot.repository.AccountRepository;
import com.be.api_pilot.service.IAccountService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AccountServiceImpl implements IAccountService {
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private AccountMapper accountMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public Page<AccountResponse> search(String keyword, Pageable pageable) {
		Page<Account> accounts = accountRepository.search(keyword, pageable);
		return accounts.map(accountMapper::toResponse);
	}
	
	@Override
	public Page<AccountResponse> getAll(Pageable pageable) {
		Page<Account> accounts = accountRepository.getAllByUser(pageable);
		return accounts.map(accountMapper::toResponse);
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse getById(Integer id) {
		Account account = accountRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		return accountMapper.toResponse(account);
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse create(CreateAccountRequest request) {
		System.out.println("Request: " + request);
		Account account = accountMapper.toEntity(request);
		
		if (accountRepository.existsByEmail(account.getEmail())) {
			throw new AppException(ErrorCode.EMAIL_EXIST);
		}
		account.setPassword(passwordEncoder.encode(request.getPassword()));
		System.out.println("Product found: " + account);
		
		account.setRole(Role.USER);
		
		return accountMapper.toResponse(accountRepository.save(account));
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse update(Integer id, UpdateAccountRequest request) {
		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		
		if (!account.getEmail().equals(request.getEmail())
			&& accountRepository.existsByEmail(request.getEmail())) {
			throw new AppException(ErrorCode.EMAIL_EXIST);
		}
		
		account.setAccountName(request.getAccountName());
		account.setContactName(request.getContactName());
		account.setEmail(request.getEmail());
		account.setAddress(request.getAddress());
		account.setPhone(request.getPhone());
		account.setRole(request.getRole());
		account.setIsActive(request.getIsActive());
		
		return accountMapper.toResponse(accountRepository.save(account));
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public Boolean delete(Integer id) {
		Account account = accountRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		accountRepository.delete(account);
		return true;
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public AccountResponse changePassword(Integer id, ChangePasswordAccountRequest request) {
		Account account = accountRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		
		if (!passwordEncoder.matches(request.getOldPassword(), account.getPassword())) {
			throw new AppException(ErrorCode.OLD_PASSWORD_INCORRECT);
		}
		if (!request.getNewPassword().equals(request.getConfirmPassword())) {
			throw new AppException(ErrorCode.PASSWORD_NOT_MATCH);
		}
		account.setPassword(passwordEncoder.encode(request.getNewPassword()));
		return accountMapper.toResponse(accountRepository.save(account));
	}
	
	@Override
	public AccountResponse getMyInfo() {
		var context = SecurityContextHolder.getContext();
		String name = context.getAuthentication().getName();
		Account account = accountRepository.findByEmail(name).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
		
		return accountMapper.toResponse(account);
	}
}
