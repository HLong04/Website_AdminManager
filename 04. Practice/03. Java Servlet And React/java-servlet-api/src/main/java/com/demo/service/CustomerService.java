package com.demo.service;

import com.demo.model.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomerService {
	List<Customer> getAllCustomer() throws SQLException;
	
	Customer getCustomerById(int id) throws SQLException;
	
	boolean addNewCustomer(Customer newCustomer) throws SQLException;
	
	boolean updateCustomer(Customer customer) throws SQLException;
	
	boolean deleteCustomer(int id) throws SQLException;
	List<Customer> searchCustomer(String keyword) throws SQLException;
}
