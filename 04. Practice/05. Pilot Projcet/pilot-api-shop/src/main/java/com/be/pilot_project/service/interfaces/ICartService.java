package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.CartDTO;

public interface ICartService {
	CartDTO getByCustomer(Integer customerId);
	
	CartDTO addItem(Integer customerId, Integer productId, Integer quantity);
	
	CartDTO updateItem(Integer customerId, Integer productId, Integer quantity);
	
	CartDTO removeItem(Integer customerId, Integer productId);
	
	void clearCart(Integer customerId);
}
