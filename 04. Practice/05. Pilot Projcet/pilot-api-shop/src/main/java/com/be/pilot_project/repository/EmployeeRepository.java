package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	Optional<Employee> findByEmail(String email);
	
	// Nhân viên thì cũng có thể bị khóa tài khoản
	List<Employee> findByIsWorking(boolean isWorking);
	
	// Tìm kiếm Employee theo tên có phân trang
	@Query("SELECT e FROM Employee e WHERE e.fullName LIKE %:keyword%")
	Page<Employee> searchByEmployeeNamePage(@Param("keyword") String keyword, Pageable pageable);
	
	// Check trùng Email của Nhân viên
	@Query(
			"SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END "
			+ "FROM Employee e WHERE e.email = :email AND (:id = 0 OR e.employeeID != :id)")
	boolean checkEmailExist(@Param("email") String email, @Param("id") Integer id);
	
	@Modifying
	@Transactional
	@Query("UPDATE Employee e SET e.roleNames = :roleNames WHERE e.employeeID = :id")
	int updateRole(@Param("id") Integer id, @Param("roleNames") String roleNames);
}
