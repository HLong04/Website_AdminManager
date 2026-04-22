package com.demo.dao;

import com.demo.model.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomerDAO {
	List<Customer> getAllCustomer();
	
	boolean addNewCustomer(Customer newCustomer);
	
	boolean updateCustomer(Customer customer);
	
	boolean deleteCustomer(int id);
	
	Customer getCustomerById(int id);
	
	List<Customer> searchCustomerByPage(String keyword, int page, int limit);
	
	int getTotalSearchCustomers(String keyword);
	
	List<Customer> getCustomersByPage(int page, int limit) throws SQLException;
	
	int getTotalCustomers() throws SQLException;
}
