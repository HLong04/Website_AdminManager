package com.demo.service;

import com.demo.dao.CustomerDAO;
import com.demo.dao.CustomerDAOImpl;
import com.demo.model.Customer;

import java.sql.SQLException;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {
	private CustomerDAO customerDAO = new CustomerDAOImpl();
	
	@Override
	public List<Customer> getAllCustomer() throws SQLException {
		return customerDAO.getAllCustomer();
	}
	
	@Override
	public Customer getCustomerById(int id) throws SQLException {
		return customerDAO.getCustomerById(id);
	}
	
	@Override
	public boolean addNewCustomer(Customer newCustomer) throws SQLException {
		return customerDAO.addNewCustomer(newCustomer);
	}
	
	@Override
	public boolean updateCustomer(Customer customer) throws SQLException {
		return customerDAO.updateCustomer(customer);
	}
	
	@Override
	public boolean deleteCustomer(Customer customer) throws SQLException {
		return customerDAO.deleteCustomer(customer);
	}
}
