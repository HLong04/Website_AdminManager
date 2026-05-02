package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.OrderDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface IOrderService {
	// Đọc
	Page<OrderDTO> getAll(Pageable pageable);
	
	Page<OrderDTO> search(String keyword, Integer customerId, Integer status,
						  LocalDateTime fromDate, LocalDateTime toDate,
						  Pageable pageable);
	
	OrderDTO getById(Integer id);
	
	OrderDTO getDetail(Integer id);
	
	List<OrderDTO> getByCustomer(Integer customerId);
	
	// Nghiệp vụ tạo/hủy
	OrderDTO createFromCart(Integer customerId,
							String deliveryProvince, String deliveryAddress,
							String voucherCode);
	
	OrderDTO cancel(Integer orderId);
	
	// Nghiệp vụ admin xử lý đơn
	OrderDTO accept(Integer orderId);
	
	OrderDTO ship(Integer orderId);
	
	OrderDTO finish(Integer orderId);
	
	OrderDTO reject(Integer orderId);
}
