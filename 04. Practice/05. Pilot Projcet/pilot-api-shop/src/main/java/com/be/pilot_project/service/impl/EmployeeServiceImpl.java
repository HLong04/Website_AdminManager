package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.EmployeeDTO;
import com.be.pilot_project.entity.Employee;
import com.be.pilot_project.enums.Role;
import com.be.pilot_project.mapper.EmployeeMapper;
import com.be.pilot_project.repository.EmployeeRepository;
import com.be.pilot_project.service.interfaces.IEmployeeService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {
	
	private final EmployeeRepository employeeRepository;
	private final EmployeeMapper employeeMapper;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional(readOnly = true)
	public Page<EmployeeDTO> getAll(Pageable pageable) {
		return employeeRepository.findAll(pageable).map(employeeMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<EmployeeDTO> searchByName(String keyword, Pageable pageable) {
		return employeeRepository
				.searchByEmployeeNamePage(keyword, pageable)
				.map(employeeMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public EmployeeDTO getById(Integer id) {
		return employeeMapper.toDto(findOrThrow(id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<EmployeeDTO> getByWorkingStatus(boolean isWorking) {
		return employeeRepository.findByIsWorking(isWorking).stream()
				.map(employeeMapper::toDto)
				.toList();
	}
	
	// --- Ghi ---
	
	@Override
	public EmployeeDTO create(EmployeeDTO dto) {
		if (employeeRepository.checkEmailExist(dto.getEmail(), 0)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		Employee employee = employeeMapper.toEntity(dto);
		employee.setPassword(passwordEncoder.encode(dto.getPassword()));
		employee.setIsWorking(true);
		
		employee.setRoleNames(Role.Employee.name());
		
		return employeeMapper.toDto(employeeRepository.save(employee));
	}
	
	@Override
	public EmployeeDTO update(Integer id, EmployeeDTO dto) {
		Employee employee = findOrThrow(id);
		
		if (employeeRepository.checkEmailExist(dto.getEmail(), id)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		employeeMapper.updateEntity(dto, employee);
		
		// Chỉ đổi password nếu có truyền lên
		if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
			employee.setPassword(passwordEncoder.encode(dto.getPassword()));
		}
		
		return employeeMapper.toDto(employeeRepository.save(employee));
	}
	
	@Override
	public void lockAccount(Integer id) {
		Employee employee = findOrThrow(id);
		employee.setIsWorking(false);
		employeeRepository.save(employee);
	}
	
	@Override
	public void unlockAccount(Integer id) {
		Employee employee = findOrThrow(id);
		employee.setIsWorking(true);
		employeeRepository.save(employee);
	}
	
	@Override
	@Transactional
	public void changeRole(Integer id, String role) {
		if (!employeeRepository.existsById(id)) {
			throw new EntityNotFoundException("Không tìm thấy employee với id: " + id);
		}
		int updated = employeeRepository.updateRole(id, role);
		
		if (updated == 0) {
			throw new RuntimeException("Cập nhật role thất bại cho employee id: " + id);
		}
	}
	
	// --- Helper ---
	private Employee findOrThrow(Integer id) {
		return employeeRepository
				.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Nhân viên không tồn tại với id: " + id));
	}
	
	public EmployeeDTO myInfo() {
		var context = SecurityContextHolder.getContext();
		String name = context.getAuthentication().getName();
		Employee employee =
				employeeRepository
						.findByEmail(name)
						.orElseThrow(() -> new EntityNotFoundException(AppConstants.USER_NOT_EXIST));
		return employeeMapper.toDto(employee);
	}
}
