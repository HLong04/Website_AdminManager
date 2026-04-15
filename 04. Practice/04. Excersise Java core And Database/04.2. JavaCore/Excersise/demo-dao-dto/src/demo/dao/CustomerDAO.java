package demo.dao;

import demo.model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerDAO {
	boolean addCustomer(Customer customer) throws SQLException;

	List<Customer> getAllCustomers() throws SQLException;

	Customer findByCMND(String soCMND) throws SQLException;

	boolean deleteCustomer(String soCMND) throws SQLException;

	boolean updateCustomer(String soCMND, Customer newInfo) throws SQLException;
}
