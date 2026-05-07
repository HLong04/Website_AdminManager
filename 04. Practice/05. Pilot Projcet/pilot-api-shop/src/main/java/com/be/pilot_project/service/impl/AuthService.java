package com.be.pilot_project.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final TokenBlacklistService blacklistService;
	
	public void logout(String token) {
		blacklistService.addToBlacklist(token);
	}
}
