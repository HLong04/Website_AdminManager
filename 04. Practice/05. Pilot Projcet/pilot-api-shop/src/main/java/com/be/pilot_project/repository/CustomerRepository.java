package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	Optional<Customer> findByEmail(String email);
	
	// List danh sách cac khach hang bi lock
	List<Customer> findByIsLocked(boolean isLocked);
	
	// Tìm kiếm Customer theo tên có phân trang
	@Query("SELECT c FROM Customer c WHERE c.customerName LIKE %:keyword%")
	Page<Customer> searchByCustomerNamePage(@Param("keyword") String keyword, Pageable pageable);
	
	// Đổi tên hàm thành checkEmailExist để tránh Spring Boot parse lỗi
	@Query(
			"SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END "
			+ "FROM Customer c WHERE c.email = :email AND (:id = 0 OR c.customerID != :id)")
	boolean checkEmailExist(@Param("email") String email, @Param("id") Integer id);
}
