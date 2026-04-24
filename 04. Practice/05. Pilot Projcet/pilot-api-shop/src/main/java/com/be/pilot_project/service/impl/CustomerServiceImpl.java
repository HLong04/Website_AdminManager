package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.repository.CustomerRepository;
import com.be.pilot_project.service.interfaces.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
	private CustomerRepository customerRepository;
	
	@Override
	public List<Customer> findAll() {
		return customerRepository.findAll();
	}
	
	@Override
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	@Override
	public Customer updateCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	@Override
	public Customer getCustomer(long id) {
		return customerRepository.getById(id);
	}
	
	@Override
	public void deleteCustomer(long id) {
		customerRepository.deleteById(id);
	}
}
