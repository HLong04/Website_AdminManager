package com.demo.service.impl;

import com.demo.dao.CustomerDAO;
import com.demo.dao.impl.CustomerDAOImpl;
import com.demo.dto.PageCustomer;
import com.demo.model.Customer;
import com.demo.service.CustomerService;

import java.sql.SQLException;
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
	public PageCustomer getCustomersByPage(int page, int limit) throws SQLException {
		List<Customer> list = customerDAO.getCustomersByPage(page, limit);
		int total = customerDAO.getTotalCustomers();
		int totalPages = (int) Math.ceil((double) total / limit);
		return new PageCustomer(list, totalPages, page);
	}
	
	@Override
	public PageCustomer searchCustomerByPage(String keyword, int page, int limit) throws SQLException {
		List<Customer> list = customerDAO.searchCustomerByPage(keyword, page, limit);
		int total = customerDAO.getTotalSearchCustomers(keyword);
		int totalPages = (int) Math.ceil((double) total / limit);
		return new PageCustomer(list, totalPages, page);
	}
}
