package demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import demo.model.Customer;

public class CustomerDAOImpl implements CustomerDAO {
	private String url = "jdbc:mysql://localhost:3306/QuanLyMuaVeTau";
	private String user = "root";
	private String password = "admin";

	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, password);
	}

	@Override
	public boolean addCustomer(Customer customer) throws SQLException {
		String sql = "INSERT INTO Customer(SoCMND, TenKH, GaDen, GiaTien) VALUES (?,?,?,?)";
		PreparedStatement sttm = getConnection().prepareStatement(sql);
		sttm.setString(1, customer.getSoCMND());
		sttm.setString(2, customer.getTenKH());
		sttm.setString(3, customer.getGaDen());
		sttm.setDouble(4, customer.getGiaTien());
		return sttm.executeUpdate() > 0;
	}

	@Override
	public List<Customer> getAllCustomers() throws SQLException {
		List<Customer> listCustomer = new ArrayList<>();
		String sql = "SELECT * FROM Customer";
		PreparedStatement sttm = getConnection().prepareStatement(sql);
		ResultSet rs = sttm.executeQuery();
		while (rs.next()) {
			String soCMND = rs.getString("SoCMND");
			String tenKH = rs.getString("TenKH");
			String gaDen = rs.getString("GaDen");
			double giaTien = rs.getDouble("GiaTien");
			listCustomer.add(new Customer(soCMND, tenKH, gaDen, giaTien));
		}
		return listCustomer;
	}

	@Override
	public Customer findByCMND(String soCMND) throws SQLException {
		String sql = "SELECT * FROM Customer WHERE SoCMND = ?";
		PreparedStatement sttm = getConnection().prepareStatement(sql);
		sttm.setString(1, soCMND);
		ResultSet rs = sttm.executeQuery();
		if (rs.next()) {
			return new Customer(rs.getString("SoCMND"), rs.getString("TenKH"), rs.getString("GaDen"),
					rs.getDouble("GiaTien"));
		}
		return null;
	}

	@Override
	public boolean deleteCustomer(String soCMND) throws SQLException {
		String sql = "DELETE FROM Customer WHERE SoCMND = ?";
		PreparedStatement sttm = getConnection().prepareStatement(sql);
		sttm.setString(1, soCMND);
		return sttm.executeUpdate() > 0;
	}

	@Override
	public boolean updateCustomer(String soCMND, Customer newInfo) throws SQLException {
		String sql = "UPDATE Customer SET TenKH = ?, GaDen = ?, GiaTien = ? WHERE SoCMND = ?";
		PreparedStatement sttm = getConnection().prepareStatement(sql);
		sttm.setString(1, newInfo.getTenKH());
		sttm.setString(2, newInfo.getGaDen());
		sttm.setDouble(3, newInfo.getGiaTien());
		sttm.setString(4, soCMND);
		return sttm.executeUpdate() > 0;
	}
}