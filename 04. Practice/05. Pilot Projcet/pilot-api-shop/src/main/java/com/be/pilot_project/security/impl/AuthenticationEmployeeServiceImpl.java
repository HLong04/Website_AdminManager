package com.be.pilot_project.security.impl;

import com.be.pilot_project.dto.AuthenticationDTO;
import com.be.pilot_project.repository.EmployeeRepository;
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
public class AuthenticationEmployeeServiceImpl implements IAuthenticationService {
	
	private final EmployeeRepository employeeRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	private final RefreshTokenService refreshTokenService;
	
	@Override
	public AuthenticationDTO AuthorizeCustomer(String username, String password) {
		var employee =
				employeeRepository
						.findByEmail(username)
						.orElseThrow(() -> new RuntimeException(AppConstants.USER_NOT_EXIST));
		if (Boolean.FALSE.equals(employee.getIsWorking())) {
			return new AuthenticationDTO(username, null, false, null, null, null);
		}
		
		if (!passwordEncoder.matches(password, employee.getPassword())) {
			return new AuthenticationDTO(username, null, false, null, null, null);
		}
		
		// Gọi JwtService để tạo token
		//		String token = jwtUtil.generateToken(username, employee.getRoleNames());
		
		String accessToken = jwtUtil.generateToken(username, employee.getRoleNames());
		String refreshToken = refreshTokenService.generateRefreshToken(username, employee.getRoleNames());
		return new AuthenticationDTO(
				username, null, true, accessToken, refreshToken, employee.getRoleNames());
	}
	
	@Override
	public boolean ChangePassword(Integer id, FormChangePassword form) {
		var employee =
				employeeRepository
						.findById(id)
						.orElseThrow(() -> new RuntimeException(AppConstants.USER_NOT_EXIST));
		
		if (!passwordEncoder.matches(form.getOldPassword(), employee.getPassword())) {
			throw new RuntimeException("Mật khẩu cũ không chính xác");
		}
		
		if (!form.getNewPassword().equals(form.getConfirmPassword())) {
			throw new RuntimeException("Mật khẩu mới và xác nhận không khớp");
		}
		
		if (passwordEncoder.matches(form.getNewPassword(), employee.getPassword())) {
			throw new RuntimeException("Mật khẩu mới không được trùng mật khẩu cũ");
		}
		
		employee.setPassword(passwordEncoder.encode(form.getNewPassword()));
		employeeRepository.save(employee);
		
		return true;
	}
}
