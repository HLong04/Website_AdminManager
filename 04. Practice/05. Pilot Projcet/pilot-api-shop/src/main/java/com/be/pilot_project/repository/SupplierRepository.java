package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
	Optional<Supplier> findByEmail(String email);
	
	@Query("SELECT s FROM Supplier s WHERE s.supplierName LIKE %:keyword%")
	Page<Supplier> searchBySupplierNamePage(@Param("keyword") String keyword, Pageable pageable);
	
	@Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END " +
			"FROM Supplier s WHERE s.email = :email AND (:id = 0 OR s.supplierID != :id)")
	boolean checkEmailExist(@Param("email") String email, @Param("id") Integer id);
}
