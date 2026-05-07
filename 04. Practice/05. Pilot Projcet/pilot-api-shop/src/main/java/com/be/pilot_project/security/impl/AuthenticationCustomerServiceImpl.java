package com.be.pilot_project.security.impl;

import com.be.pilot_project.dto.AuthenticationDTO;
import com.be.pilot_project.enums.Role;
import com.be.pilot_project.repository.CustomerRepository;
import com.be.pilot_project.security.JwtUtil;
import com.be.pilot_project.service.impl.RefreshTokenService;
import com.be.pilot_project.service.interfaces.IAuthenticationService;
import com.be.pilot_project.utils.AppConstants;
import com.be.pilot_project.utils.FormChangePassword;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationCustomerServiceImpl implements IAuthenticationService {
	
	private final CustomerRepository customerRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	private final RefreshTokenService refreshTokenService;
	
	@Override
	public AuthenticationDTO AuthorizeCustomer(String username, String password) {
		var customer =
				customerRepository
						.findByEmail(username)
						.orElseThrow(() -> new RuntimeException(AppConstants.USER_NOT_EXIST));
		
		if (Boolean.TRUE.equals(customer.getIsLocked())) {
			return new AuthenticationDTO(username, null, false, null, null, null);
		}
		
		if (!passwordEncoder.matches(password, customer.getPassword())) {
			return new AuthenticationDTO(username, null, false, null, null, null);
		}
		
		String accessToken = jwtUtil.generateToken(username, Role.Customer.name());
		String refreshToken = refreshTokenService.generateRefreshToken(username, Role.Customer.name());
		return new AuthenticationDTO(
				username, null, true, accessToken, refreshToken, Role.Customer.name());
	}
	
	@Override
	public boolean ChangePassword(Integer id, FormChangePassword form) {
		var customer =
				customerRepository
						.findById(id)
						.orElseThrow(() -> new RuntimeException(AppConstants.USER_NOT_EXIST));
		
		if (!passwordEncoder.matches(form.getOldPassword(), customer.getPassword())) {
			throw new RuntimeException("Mật khẩu cũ không chính xác");
		}
		
		if (!form.getNewPassword().equals(form.getConfirmPassword())) {
			throw new RuntimeException("Mật khẩu xác nhận không khớp");
		}
		
		if (passwordEncoder.matches(form.getNewPassword(), customer.getPassword())) {
			throw new RuntimeException("Mật khẩu mới không được trùng mật khẩu cũ");
		}
		
		customer.setPassword(passwordEncoder.encode(form.getNewPassword()));
		customerRepository.save(customer);
		return true;
	}
}
