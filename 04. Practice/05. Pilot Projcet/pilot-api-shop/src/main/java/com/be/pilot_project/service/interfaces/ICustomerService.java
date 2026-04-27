package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Customer;
import org.springframework.data.domain.Page;

public interface ICustomerService {
	Page<Customer> searchCustomers(String keyword, int page, int size);
	Customer getCustomerById(Integer id);
	Customer createCustomer(Customer customer);
	Customer updateCustomer(Integer id, Customer customer);
	void toggleLockStatus(Integer id);
}