package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Customer;

import java.util.List;

public interface CustomerService {
	
	List<Customer> findAll();
	public Customer createCustomer(Customer customer);
	public Customer updateCustomer(Customer customer);
	public Customer getCustomer(long id);
	public  void  deleteCustomer(long id);
}
