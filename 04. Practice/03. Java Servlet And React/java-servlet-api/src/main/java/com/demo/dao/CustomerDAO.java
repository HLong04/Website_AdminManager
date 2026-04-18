package com.demo.dao;

import com.demo.model.Customer;
import java.util.List;

public interface CustomerDAO {
	List<Customer> getAllCustomer();
	
	boolean addNewCustomer(Customer newCustomer);
	
	boolean updateCustomer(Customer customer);
	
	boolean deleteCustomer(int id);
	
	Customer getCustomerById(int id);
	
	List<Customer> searchCustomer(String keyword);
}
