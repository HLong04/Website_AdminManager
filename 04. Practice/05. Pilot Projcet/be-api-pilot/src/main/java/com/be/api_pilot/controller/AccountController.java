package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.ChangePasswordAccountRequest;
import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.request.UpdateAccountRequest;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/accounts")
public class AccountController {
	@Autowired
	private IAccountService accountService;
	
	@GetMapping
	public ResponseEntity<Page<AccountResponse>> getAll(Pageable pageable) {
		Page<AccountResponse> accounts = accountService.getAll(pageable);
		return new ResponseEntity<>(accounts, HttpStatus.OK);
	}
	
	@GetMapping("search")
	public ResponseEntity<Page<AccountResponse>> search(@RequestParam String keyword,
														Pageable pageable) {
		Page<AccountResponse> accounts = accountService.search(keyword, pageable);
		return new ResponseEntity<>(accounts, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<AccountResponse> getById(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(accountService.getById(id));
	}
	
	@PostMapping
	public ResponseEntity<AccountResponse> create(@RequestBody CreateAccountRequest request) {
		AccountResponse accountResponse = accountService.create(request);
		return new ResponseEntity<>(accountResponse, HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<AccountResponse> update(@PathVariable Integer id,
												  @RequestBody UpdateAccountRequest request) {
		AccountResponse accountResponse = accountService.update(id, request);
		return new ResponseEntity<>(accountResponse, HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Boolean> delete(@PathVariable Integer id) {
		return ResponseEntity.ok(accountService.delete(id));
	}
	
	@PatchMapping("chang-password/{id}")
	public ResponseEntity<AccountResponse> changePassword(@PathVariable Integer id,
														  @RequestBody ChangePasswordAccountRequest request) {
		AccountResponse accountResponse = accountService.changePassword(id, request);
		return new ResponseEntity<>(accountResponse, HttpStatus.OK);
	}
}
