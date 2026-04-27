package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
	
	// 1. Hàm cơ bản của bạn (Nên dùng Optional để tránh NullPointerException)
	Optional<Cart> findByCustomer_CustomerID(Integer customerID);
	
	// =========================================================================
	// 2. TỐI ƯU HIỆU NĂNG: LẤY GIỎ HÀNG KÈM THEO ITEM VÀ SẢN PHẨM (Chống N+1)
	// Dùng cái này khi load trang "Giỏ hàng" cho User
	// =========================================================================
	@Query("SELECT c FROM Cart c " +
			"LEFT JOIN FETCH c.items ci " +
			"LEFT JOIN FETCH ci.product " + // Lấy luôn Tên, Giá, Ảnh của Product
			"WHERE c.customer.customerID = :customerId")
	Optional<Cart> findByCustomerIdWithDetails(@Param("customerId") Integer customerId);
}
