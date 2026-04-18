package com.demo.service;

import com.demo.dao.CustomerDAO;
import com.demo.dao.CustomerDAOImpl;
import com.demo.model.Customer;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {
	private CustomerDAO customerDAO = new CustomerDAOImpl();
	
	@Override
	public List<Customer> getAllCustomer() {
		return customerDAO.getAllCustomer();
	}
	
	@Override
	public Customer getCustomerById(int id) {
		return customerDAO.getCustomerById(id);
	}
	
	@Override
	public boolean addNewCustomer(Customer newCustomer) {
		return customerDAO.addNewCustomer(newCustomer);
	}
	
	@Override
	public boolean updateCustomer(Customer customer) {
		return customerDAO.updateCustomer(customer);
	}
	
	@Override
	public boolean deleteCustomer(int id) {
		return customerDAO.deleteCustomer(id);
	}
	
	@Override
	public List<Customer> searchCustomer(String keyword) {
		return customerDAO.searchCustomer(keyword);
	}
}
