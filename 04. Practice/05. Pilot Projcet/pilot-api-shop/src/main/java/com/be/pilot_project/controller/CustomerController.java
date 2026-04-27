package com.be.pilot_project.controller;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.mapper.CustomerMapper;
import com.be.pilot_project.service.interfaces.ICustomerService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("*")
public class CustomerController {
	
	@Autowired
	private ICustomerService customerService;
	
	@Autowired
	private CustomerMapper customerMapper;
	
	@GetMapping
	public ResponseEntity<Page<CustomerDTO>> getCustomers(
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size
	) {
		Page<Customer> customerPage = customerService.searchCustomers(keyword, page, size);
		return ResponseEntity.ok(customerPage.map(customerMapper::toDto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Integer id) {
		Customer customer = customerService.getCustomerById(id);
		return ResponseEntity.ok(customerMapper.toDto(customer));
	}
	
	@PostMapping
	public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody CustomerDTO dto) {
		Customer entity = customerMapper.toEntity(dto);
		Customer savedCustomer = customerService.createCustomer(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(customerMapper.toDto(savedCustomer));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CustomerDTO> updateCustomer(
			@PathVariable Integer id,
			@Valid @RequestBody CustomerDTO dto) {
		Customer entity = customerMapper.toEntity(dto);
		Customer updatedCustomer = customerService.updateCustomer(id, entity);
		return ResponseEntity.ok(customerMapper.toDto(updatedCustomer));
	}
	
	@PatchMapping("/{id}/toggle-lock")
	public ResponseEntity<String> toggleLockStatus(@PathVariable Integer id) {
		customerService.toggleLockStatus(id);
		return ResponseEntity.ok("Đã thay đổi trạng thái khóa của Khách hàng!");
	}
}