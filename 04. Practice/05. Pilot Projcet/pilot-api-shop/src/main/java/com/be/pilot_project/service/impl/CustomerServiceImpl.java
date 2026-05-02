package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.entity.Province;
import com.be.pilot_project.mapper.CustomerMapper;
import com.be.pilot_project.repository.CustomerRepository;
import com.be.pilot_project.repository.ProvinceRepository;
import com.be.pilot_project.service.interfaces.ICustomerService;
import com.be.pilot_project.utils.FormChangePassword;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomerServiceImpl implements ICustomerService {
	
	private final CustomerRepository customerRepository;
	private final ProvinceRepository provinceRepository;
	private final CustomerMapper customerMapper;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional(readOnly = true)
	public Page<CustomerDTO> getAll(Pageable pageable) {
		return customerRepository.findAll(pageable)
				.map(customerMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<CustomerDTO> searchByName(String keyword, Pageable pageable) {
		return customerRepository.searchByCustomerNamePage(keyword, pageable)
				.map(customerMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public CustomerDTO getById(Integer id) {
		return customerMapper.toDto(findOrThrow(id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<CustomerDTO> getByLockedStatus(boolean isLocked) {
		return customerRepository.findByIsLocked(isLocked)
				.stream()
				.map(customerMapper::toDto)
				.toList();
	}
	
	@Override
	public CustomerDTO create(CustomerDTO dto) {
		if (customerRepository.checkEmailExist(dto.getEmail(), 0)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		Customer customer = customerMapper.toEntity(dto);
		customer.setPassword(passwordEncoder.encode(dto.getPassword()));
		customer.setIsLocked(false);
		
		// Gán province nếu có
		if (dto.getProvinceName() != null) {
			Province province = provinceRepository.findById(dto.getProvinceName())
					.orElseThrow(() -> new EntityNotFoundException(
							"Tỉnh/thành không tồn tại: " + dto.getProvinceName()));
			customer.setProvince(province);
		}
		
		return customerMapper.toDto(customerRepository.save(customer));
	}
	
	@Override
	public CustomerDTO update(Integer id, CustomerDTO dto) {
		Customer customer = findOrThrow(id);
		
		if (customerRepository.checkEmailExist(dto.getEmail(), id)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		customerMapper.updateEntity(dto, customer);
		
		// Cập nhật province nếu có thay đổi
		if (dto.getProvinceName() != null) {
			Province province = provinceRepository.findById(dto.getProvinceName())
					.orElseThrow(() -> new EntityNotFoundException(
							"Tỉnh/thành không tồn tại: " + dto.getProvinceName()));
			customer.setProvince(province);
		}
		
		// Không đổi password qua update thông thường
		if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
			customer.setPassword(passwordEncoder.encode(dto.getPassword()));
		}
		
		return customerMapper.toDto(customerRepository.save(customer));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		customerRepository.deleteById(id);
	}
	
	@Override
	public void lockAccount(Integer id) {
		Customer customer = findOrThrow(id);
		customer.setIsLocked(true);
		customerRepository.save(customer);
	}
	
	@Override
	public void unlockAccount(Integer id) {
		Customer customer = findOrThrow(id);
		customer.setIsLocked(false);
		customerRepository.save(customer);
	}
	
	@Override
	public void changePassword(Integer id, FormChangePassword form) {
		Customer customer = findOrThrow(id);
		
		if (!form.getNewPassword().equals(form.getConfirmPassword())) {
			throw new IllegalArgumentException("Mật khẩu xác nhận không khớp");
		}
		
		if (form.getNewPassword().length() < 6) {
			throw new IllegalArgumentException("Mật khẩu mới phải có ít nhất 6 ký tự");
		}
		
		customer.setPassword(passwordEncoder.encode(form.getNewPassword()));
		customerRepository.save(customer);
	}
	
	private Customer findOrThrow(Integer id) {
		return customerRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Khách hàng không tồn tại với id: " + id));
	}
}