package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.CartDTO;
import com.be.pilot_project.dto.CartItemDTO;
import com.be.pilot_project.entity.Cart;
import com.be.pilot_project.entity.CartItem;
import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.entity.Product;
import com.be.pilot_project.mapper.CartItemMapper;
import com.be.pilot_project.mapper.CartMapper;
import com.be.pilot_project.repository.CartItemRepository;
import com.be.pilot_project.repository.CartRepository;
import com.be.pilot_project.repository.ProductRepository;
import com.be.pilot_project.service.interfaces.ICartService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class CartServiceImpl implements ICartService {
	
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final ProductRepository productRepository;
	private final CartMapper cartMapper;
	private final CartItemMapper cartItemMapper;
	
	@Override
	@Transactional(readOnly = true)
	public CartDTO getByCustomer(Integer customerId) {
		Cart cart = findOrCreateCart(customerId);
		return toCartDTO(cart);
	}
	
	@Override
	public CartDTO addItem(Integer customerId, Integer productId, Integer quantity) {
		if (quantity <= 0) {
			throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
		}
		
		Cart cart = findOrCreateCart(customerId);
		Product product = findProductOrThrow(productId);
		
		// Nếu sản phẩm đã có trong giỏ thì cộng thêm số lượng
		CartItem.CartItemId itemId = new CartItem.CartItemId(cart.getCartID(), productId);
		CartItem item =
				cartItemRepository
						.findById(itemId)
						.orElseGet(
								() -> {
									CartItem newItem = new CartItem();
									newItem.setId(itemId);
									newItem.setCart(cart);
									newItem.setProduct(product);
									newItem.setQuantity(0);
									return newItem;
								});
		
		item.setQuantity(item.getQuantity() + quantity);
		cartItemRepository.save(item);
		
		cart.setUpdatedTime(LocalDateTime.now());
		return toCartDTO(cartRepository.save(cart));
	}
	
	@Override
	public CartDTO updateItem(Integer customerId, Integer productId, Integer quantity) {
		if (quantity <= 0) {
			throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
		}
		
		Cart cart = findCartOrThrow(customerId);
		CartItem.CartItemId itemId = new CartItem.CartItemId(cart.getCartID(), productId);
		CartItem item =
				cartItemRepository
						.findById(itemId)
						.orElseThrow(
								() ->
										new EntityNotFoundException("Sản phẩm không có trong giỏ hàng: " + productId));
		
		item.setQuantity(quantity);
		cartItemRepository.save(item);
		
		cart.setUpdatedTime(LocalDateTime.now());
		return toCartDTO(cartRepository.save(cart));
	}
	
	@Override
	public CartDTO removeItem(Integer customerId, Integer productId) {
		Cart cart = findCartOrThrow(customerId);
		CartItem.CartItemId itemId = new CartItem.CartItemId(cart.getCartID(), productId);
		
		if (!cartItemRepository.existsById(itemId)) {
			throw new EntityNotFoundException("Sản phẩm không có trong giỏ hàng: " + productId);
		}
		
		cartItemRepository.deleteById(itemId);
		
		cart.setUpdatedTime(LocalDateTime.now());
		return toCartDTO(cartRepository.save(cart));
	}
	
	@Override
	public void clearCart(Integer customerId) {
		Cart cart = findCartOrThrow(customerId);
		cartItemRepository.deleteByCart_CartID(cart.getCartID());
		cart.setUpdatedTime(LocalDateTime.now());
		cartRepository.save(cart);
	}
	
	// --- Helper ---
	
	// Tìm giỏ hàng, nếu chưa có thì tạo mới — customer lần đầu vào giỏ
	private Cart findOrCreateCart(Integer customerId) {
		return cartRepository
				.findByCustomer_CustomerID(customerId)
				.orElseGet(
						() -> {
							Cart newCart = new Cart();
							Customer customer = new Customer();
							customer.setCustomerID(customerId);
							newCart.setCustomer(customer);
							newCart.setCreatedTime(LocalDateTime.now());
							return cartRepository.save(newCart);
						});
	}
	
	private Cart findCartOrThrow(Integer customerId) {
		return cartRepository
				.findByCustomer_CustomerID(customerId)
				.orElseThrow(
						() ->
								new EntityNotFoundException("Giỏ hàng không tồn tại cho customer: " + customerId));
	}
	
	private Product findProductOrThrow(Integer productId) {
		return productRepository
				.findById(productId)
				.orElseThrow(() -> new EntityNotFoundException("Sản phẩm không tồn tại: " + productId));
	}
	
	// tính totalAmount và subTotal tại đây vì không lưu trong DB
	private CartDTO toCartDTO(Cart cart) {
		CartDTO dto = cartMapper.toDto(cart);
		
		List<CartItemDTO> itemDTOs =
				cartItemRepository.findByCart_CartID(cart.getCartID()).stream()
						.map(
								item -> {
									CartItemDTO itemDTO = cartItemMapper.toDto(item);
									// subTotal = price × quantity
									if (itemDTO.getPrice() != null) {
										itemDTO.setSubTotal(
												itemDTO.getPrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity())));
									}
									return itemDTO;
								})
						.toList();
		
		dto.setItems(itemDTOs);
		
		// totalAmount = tổng tất cả subTotal
		BigDecimal total =
				itemDTOs.stream()
						.map(CartItemDTO::getSubTotal)
						.filter(Objects::nonNull)
						.reduce(BigDecimal.ZERO, BigDecimal::add);
		dto.setTotalAmount(total);
		
		return dto;
	}
}
