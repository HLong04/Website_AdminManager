package com.be.pilot_project.repository;

import com.be.pilot_project.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, CartItem.CartItemId> {
	
	// Giữ nguyên của bạn
	List<CartItem> findByCart_CartID(Integer cartID);
	// Dùng để XÓA SẠCH giỏ hàng cực nhanh bằng 1 câu SQL (Sau khi User thanh toán thành công)
	void deleteByCart_CartID(Integer cartId);
	
	// Dùng khi Admin xóa 1 Product khỏi hệ thống, phải quét xem có giỏ hàng nào
	// đang ngậm Product này không để dọn dẹp tránh lỗi khóa ngoại
	void deleteByProduct_ProductID(Integer productId);
}