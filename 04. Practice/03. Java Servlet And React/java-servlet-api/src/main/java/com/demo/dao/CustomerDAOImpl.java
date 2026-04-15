package com.demo.dao;

import com.demo.driver.MySQLDriver;
import com.demo.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {
	Connection connection = MySQLDriver.getConnection();
	
	@Override
	public List<Customer> getAllCustomer() throws SQLException {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM customers";
		PreparedStatement stm = connection.prepareStatement(sql);
		ResultSet rs = stm.executeQuery();
		while (rs.next()) {
			int id = rs.getInt("id");
			String firstName = rs.getString("firstName");
			String lastName = rs.getString("lastName");
			String email = rs.getString("email");
			String phone = rs.getString("phone");
			String address = rs.getString("address");
			String description = rs.getString("description");
			Customer customer = new Customer(id, firstName, lastName, email, phone, address, description);
			listCustomer.add(customer);
		}
		stm.close();
		rs.close();
		return listCustomer;
	}
	
	@Override
	public boolean addNewCustomer(Customer newCustomer) throws SQLException {
		String sql = "INSERT INTO customers (firstName, lastName, email, phone, address, description)" +
				" VALUES (?, ?, ?, ?, ?, ?)";
		PreparedStatement stm = connection.prepareStatement(sql);
		stm.setString(1, newCustomer.getFirstName());
		stm.setString(2, newCustomer.getLastName());
		stm.setString(3, newCustomer.getEmail());
		stm.setString(4, newCustomer.getPhone());
		stm.setString(5, newCustomer.getAddress());
		stm.setString(6, newCustomer.getDescription());
		stm.executeUpdate();
		stm.close();
		return false;
	}
	
	@Override
	public boolean updateCustomer(Customer customer) throws SQLException {
		String sql = "UPDATE s SET firstName = ?, lastName = ?, email = ?, phone = ?, address = ?, description = ? WHERE id = ?";
		PreparedStatement stm = connection.prepareStatement(sql);
		stm.setString(1, customer.getFirstName());
		stm.setString(2, customer.getLastName());
		stm.setString(3, customer.getEmail());
		stm.setString(4, customer.getPhone());
		stm.setString(5, customer.getAddress());
		stm.setString(6, customer.getDescription());
		stm.setInt(7, customer.getId());
		stm.executeUpdate();
		stm.close();
		return false;
	}
	
	@Override
	public boolean deleteCustomer(Customer customer) throws SQLException {
		String sql = "DELETE FROM customers WHERE id = ?";
		PreparedStatement stm = connection.prepareStatement(sql);
		stm.setInt(1, customer.getId());
		stm.executeUpdate();
		stm.close();
		return false;
	}
	
	@Override
	public Customer getCustomerById(int id) throws SQLException {
		Customer customer = null;
		String sql = "SELECT * FROM customers WHERE id = ?";
		PreparedStatement stm = connection.prepareStatement(sql);
		stm.setInt(1, id);
		ResultSet rs = stm.executeQuery();
		if (rs.next()) {
			String firstName = rs.getString("firstName");
			String lastName = rs.getString("lastName");
			String email = rs.getString("email");
			String phone = rs.getString("phone");
			String address = rs.getString("address");
			String description = rs.getString("description");
			customer = new Customer(id, firstName, lastName, email, phone, address, description);
		}
		stm.close();
		rs.close();
		return customer;
	}
}
