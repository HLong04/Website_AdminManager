package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
	// Lấy tất cả đơn hàng của 1 khách hàng (Dùng cho trang "Đơn hàng của tôi" bên User)
	List<Order> findByCustomer_CustomerID(Integer customerID);
	
	// Lấy tất cả đơn theo trạng thái
	List<Order> findByOrderStatus_Status(Integer status);
	
	// =========================================================================
	// TRÙM CUỐI LỌC ĐƠN HÀNG (Dành cho Admin)
	// =========================================================================
	@Query("SELECT o FROM Order o " +
			"LEFT JOIN o.customer c " + // Dùng LEFT JOIN phòng trường hợp đơn hàng của khách Vãng lai (không có ID)
			"WHERE (:customerId IS NULL OR c.customerID = :customerId) " +
			"AND (:keyword IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
			"AND (:status IS NULL OR o.orderStatus.status = :status) " +
			"AND (cast(:fromDate as timestamp) IS NULL OR o.orderTime >= :fromDate) " +
			"AND (cast(:toDate as timestamp) IS NULL OR o.orderTime <= :toDate)")
	Page<Order> searchOrdersWithFilters(
			@Param("keyword") String keyword,          // Tìm theo tên khách hàng
			@Param("customerId") Integer customerId,   // Lọc chính xác theo ID khách
			@Param("status") Integer status,           // Lọc theo trạng thái đơn
			@Param("fromDate") LocalDateTime fromDate, // Từ ngày (Tính theo giờ tạo đơn)
			@Param("toDate") LocalDateTime toDate,     // Đến ngày
			Pageable pageable
	);
	
	// =========================================================================
	// LẤY CHI TIẾT ĐƠN HÀNG KÈM SẢN PHẨM
	// =========================================================================
	@Query("SELECT o FROM Order o " +
			"LEFT JOIN FETCH o.orderDetails od " +
			"LEFT JOIN FETCH od.product " + // Kéo luôn thông tin Product trong chi tiết đơn lên
			"WHERE o.orderID = :orderId")
	Optional<Order> findByIdWithDetails(@Param("orderId") Integer orderId);
}
