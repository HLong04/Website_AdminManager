package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.repository.CustomerRepository;
import com.be.pilot_project.service.interfaces.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements ICustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public Page<Customer> searchCustomers(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		String safeKeyword = (keyword == null) ? "" : keyword;
		return customerRepository.searchByCustomerNamePage(safeKeyword, pageable);
	}
	
	@Override
	public Customer getCustomerById(Integer id) {
		return customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy Khách hàng!"));
	}
	
	@Override
	public Customer createCustomer(Customer customer) {
		// 1. Kiểm tra trùng Email
		if (customerRepository.checkEmailExist(customer.getEmail(), 0)) {
			throw new RuntimeException("Email này đã được sử dụng!");
		}
		
		// 2. MÃ HÓA MẬT KHẨU TRƯỚC KHI LƯU
		if (customer.getPassword() != null) {
			String encodedPassword = passwordEncoder.encode(customer.getPassword());
			customer.setPassword(encodedPassword);
		}
		
		customer.setCustomerID(null);
		return customerRepository.save(customer);
	}
	
	@Override
	public Customer updateCustomer(Integer id, Customer customer) {
		Customer existingCustomer = getCustomerById(id);
		
		if (customerRepository.checkEmailExist(customer.getEmail(), id)) {
			throw new RuntimeException("Email này đã bị người khác sử dụng!");
		}
		
		existingCustomer.setCustomerName(customer.getCustomerName());
		existingCustomer.setContactName(customer.getContactName());
		existingCustomer.setAddress(customer.getAddress());
		existingCustomer.setPhone(customer.getPhone());
		existingCustomer.setEmail(customer.getEmail());
		existingCustomer.setProvince(customer.getProvince());
		existingCustomer.setIsLocked(customer.getIsLocked());
		
		// 3. XỬ LÝ MẬT KHẨU KHI UPDATE
		// Nếu người dùng có nhập mật khẩu mới thì mới mã hóa và lưu đè lên
		if (customer.getPassword() != null && !customer.getPassword().isEmpty()) {
			String encodedPassword = passwordEncoder.encode(customer.getPassword());
			existingCustomer.setPassword(encodedPassword);
		}
		
		return customerRepository.save(existingCustomer);
	}
	
	@Override
	public void toggleLockStatus(Integer id) {
		Customer customer = getCustomerById(id);
		customer.setIsLocked(!customer.getIsLocked());
		customerRepository.save(customer);
	}
}