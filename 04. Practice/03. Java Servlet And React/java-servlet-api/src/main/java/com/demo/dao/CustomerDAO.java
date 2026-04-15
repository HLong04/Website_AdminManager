package com.demo.dao;
import com.demo.model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerDAO {
	List<Customer> getAllCustomer() throws SQLException;
	boolean addNewCustomer(Customer newCustomer) throws SQLException;
	boolean updateCustomer(Customer customer) throws SQLException;
	boolean deleteCustomer(Customer customer)throws SQLException;
	Customer getCustomerById(int id) throws SQLException;
}
