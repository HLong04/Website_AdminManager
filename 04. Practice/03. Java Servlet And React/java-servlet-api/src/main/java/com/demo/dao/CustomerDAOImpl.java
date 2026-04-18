package com.demo.dao;

import com.demo.driver.MySQLDriver;
import com.demo.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {
	Connection connection = MySQLDriver.getConnection();
	
	@Override
	public List<Customer> searchCustomer(String keyword) {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM customers WHERE firstName LIKE ? OR lastName LIKE ? OR email LIKE ? OR phone LIKE ? OR address LIKE ? OR description LIKE ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			for (int i = 1; i <= 6; i++) {
				stm.setString(i, "%" + keyword + "%");
			}
			ResultSet rs = stm.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String firstName = rs.getString("firstName");
				String lastName = rs.getString("lastName");
				Date birthDate = rs.getDate("birthDate");
				String email = rs.getString("email");
				String phone = rs.getString("phone");
				String address = rs.getString("address");
				String description = rs.getString("description");
				Customer customer = new Customer(id, firstName, lastName, birthDate, email, phone, address, description);
				listCustomer.add(customer);
			}
			stm.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listCustomer;
	}
	
	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM customers";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			ResultSet rs = stm.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String firstName = rs.getString("firstName");
				String lastName = rs.getString("lastName");
				Date birthDate = rs.getDate("birthDate");
				String email = rs.getString("email");
				String phone = rs.getString("phone");
				String address = rs.getString("address");
				String description = rs.getString("description");
				Customer customer = new Customer(id, firstName, lastName, birthDate, email, phone, address, description);
				listCustomer.add(customer);
			}
			stm.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listCustomer;
	}
	
	@Override
	public boolean addNewCustomer(Customer newCustomer) {
		String sql = "INSERT INTO customers (firstName, lastName, birthDate, email, phone, address, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
		
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setString(1, newCustomer.getFirstName());
			stm.setString(2, newCustomer.getLastName());
			stm.setDate(3, new java.sql.Date(newCustomer.getBirthDate().getTime()));
			stm.setString(4, newCustomer.getEmail());
			stm.setString(5, newCustomer.getPhone());
			stm.setString(6, newCustomer.getAddress());
			stm.setString(7, newCustomer.getDescription());
			int rows = stm.executeUpdate();
			stm.close();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	@Override
	public boolean updateCustomer(Customer customer) {
		String sql = "UPDATE customers SET firstName = ?, lastName = ?, birthDate = ?,email = ?, phone = ?, address = ?, description = ? WHERE id = ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setString(1, customer.getFirstName());
			stm.setString(2, customer.getLastName());
			stm.setDate(3, new java.sql.Date(customer.getBirthDate().getTime()));
			stm.setString(4, customer.getEmail());
			stm.setString(5, customer.getPhone());
			stm.setString(6, customer.getAddress());
			stm.setString(7, customer.getDescription());
			stm.setInt(8, customer.getId());
			int rows = stm.executeUpdate();
			stm.close();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	@Override
	public boolean deleteCustomer(int id) {
		String sql = "DELETE FROM customers WHERE id = ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setInt(1, id);
			int rows = stm.executeUpdate();
			stm.close();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	@Override
	public Customer getCustomerById(int id) {
		Customer customer = null;
		String sql = "SELECT * FROM customers WHERE id = ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setInt(1, id);
			ResultSet rs = stm.executeQuery();
			if (rs.next()) {
				String firstName = rs.getString("firstName");
				String lastName = rs.getString("lastName");
				Date birthDate = rs.getDate("birthDate");
				String email = rs.getString("email");
				String phone = rs.getString("phone");
				String address = rs.getString("address");
				String description = rs.getString("description");
				customer = new Customer(id, firstName, lastName, birthDate, email, phone, address, description);
			}
			stm.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return customer;
	}
}