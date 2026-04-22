package com.demo.dao.impl;

import com.demo.dao.CustomerDAO;
import com.demo.config.DBConnection;
import com.demo.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {
	Connection connection = DBConnection.getConnection();
	
	@Override
	public List<Customer> searchCustomerByPage(String keyword, int page, int limit) {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM customers WHERE firstName LIKE ? OR lastName LIKE ? ORDER BY id DESC LIMIT ? OFFSET ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setString(1, "%" + keyword + "%");
			stm.setString(2, "%" + keyword + "%");
			stm.setInt(3, limit);
			stm.setInt(4, (page - 1) * limit);
			ResultSet rs = stm.executeQuery();
			
			while (rs.next()) {
				listCustomer.add(mapRow(rs));
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - searchCustomerByPage]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi tìm kiếm khách hàng phân trang", e);
		}
		return listCustomer;
	}
	
	@Override
	public int getTotalSearchCustomers(String keyword) {
		int total = 0;
		String sql = "SELECT COUNT(*) FROM customers WHERE firstName LIKE ? OR lastName LIKE ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setString(1, "%" + keyword + "%");
			stm.setString(2, "%" + keyword + "%");
			
			ResultSet rs = stm.executeQuery();
			if (rs.next()) {
				total = rs.getInt(1);
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - getTotalSearchCustomers]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi đếm tổng kết quả tìm kiếm", e);
		}
		return total;
	}
	
	@Override
	public List<Customer> getCustomersByPage(int page, int limit) {
		List<Customer> listCustomer = new ArrayList<>();
		int offset = (page - 1) * limit;
		String sql = "SELECT * FROM customers ORDER BY id DESC LIMIT ? OFFSET ?";
		
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			stm.setInt(1, limit);
			stm.setInt(2, offset);
			
			ResultSet rs = stm.executeQuery();
			while (rs.next()) {
				listCustomer.add(mapRow(rs));
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - getCustomersByPage]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi lấy danh sách khách hàng phân trang", e);
		}
		return listCustomer;
	}
	
	@Override
	public int getTotalCustomers() {
		int total = 0;
		String sql = "SELECT COUNT(*) FROM customers";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			ResultSet rs = stm.executeQuery();
			if (rs.next()) {
				total = rs.getInt(1);
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - getTotalCustomers]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi đếm tổng số lượng khách hàng", e);
		}
		return total;
	}
	
	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM customers";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			ResultSet rs = stm.executeQuery();
			
			while (rs.next()) {
				listCustomer.add(mapRow(rs));
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - getAllCustomer]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi lấy toàn bộ danh sách khách hàng", e);
		}
		return listCustomer;
	}
	
	@Override
	public boolean addNewCustomer(Customer newCustomer) {
		String sql = "INSERT INTO customers (firstName, lastName, birthDate, email, phone, address, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			setCustomerSTM(stm, newCustomer);
			int rows = stm.executeUpdate();
			
			stm.close();
			return rows > 0;
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - addNewCustomer]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi thêm mới khách hàng", e);
		}
	}
	
	@Override
	public boolean updateCustomer(Customer customer) {
		String sql = "UPDATE customers SET firstName = ?, lastName = ?, birthDate = ?, email = ?, phone = ?, address = ?, description = ? WHERE id = ?";
		try {
			PreparedStatement stm = connection.prepareStatement(sql);
			setCustomerSTM(stm, customer);
			stm.setInt(8, customer.getId());
			int rows = stm.executeUpdate();
			
			stm.close();
			return rows > 0;
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - updateCustomer]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi cập nhật thông tin khách hàng", e);
		}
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
			System.err.println("[LỖI SQL - deleteCustomer]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi xóa khách hàng", e);
		}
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
				customer = mapRow(rs);
			}
			
			rs.close();
			stm.close();
		} catch (SQLException e) {
			System.err.println("[LỖI SQL - getCustomerById]: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Lỗi khi tìm khách hàng theo ID", e);
		}
		return customer;
	}
	
	// CÁC HÀM HỖ TRỢ
	
	private Customer mapRow(ResultSet rs) throws SQLException {
		return new Customer(
				rs.getInt("id"),
				rs.getString("firstName"),
				rs.getString("lastName"),
				rs.getDate("birthDate"),
				rs.getString("email"),
				rs.getString("phone"),
				rs.getString("address"),
				rs.getString("description")
		);
	}
	
	private void setCustomerSTM(PreparedStatement stm, Customer customer) throws SQLException {
		stm.setString(1, customer.getFirstName());
		stm.setString(2, customer.getLastName());
		stm.setDate(3, new java.sql.Date(customer.getBirthDate().getTime()));
		stm.setString(4, customer.getEmail());
		stm.setString(5, customer.getPhone());
		stm.setString(6, customer.getAddress());
		stm.setString(7, customer.getDescription());
	}
}