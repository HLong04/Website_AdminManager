package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.CartDTO;
import com.be.pilot_project.service.interfaces.ICartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/carts")
@RequiredArgsConstructor
public class CartController {
	
	private final ICartService cartService;
	
	/**
	 * Lấy thông tin giỏ hàng của khách hàng.
	 * Nếu khách hàng chưa có giỏ hàng, hệ thống sẽ tự động tạo mới (nhờ logic ở Service).
	 *
	 * @param customerId ID của khách hàng
	 * @return CartDTO thông tin giỏ hàng và danh sách sản phẩm, kèm tổng tiền
	 */
	@GetMapping("/{customerId}")
	public ResponseEntity<CartDTO> getCart(@PathVariable Integer customerId) {
		return ResponseEntity.ok(cartService.getByCustomer(customerId));
	}
	
	/**
	 * Thêm sản phẩm vào giỏ hàng.
	 *
	 * @param customerId ID của khách hàng
	 * @param productId  ID của sản phẩm cần thêm
	 * @param quantity   Số lượng cần thêm
	 * @return CartDTO giỏ hàng sau khi cập nhật
	 */
	@PostMapping("/{customerId}/items")
	public ResponseEntity<CartDTO> addItem(
			@PathVariable Integer customerId,
			@RequestParam Integer productId,
			@RequestParam Integer quantity) {
		return ResponseEntity.ok(cartService.addItem(customerId, productId, quantity));
	}
	
	/**
	 * Cập nhật số lượng của một sản phẩm đã có trong giỏ hàng.
	 *
	 * @param customerId ID của khách hàng
	 * @param productId  ID của sản phẩm cần cập nhật
	 * @param quantity   Số lượng mới
	 * @return CartDTO giỏ hàng sau khi cập nhật
	 */
	@PutMapping("/{customerId}/items/{productId}")
	public ResponseEntity<CartDTO> updateItem(
			@PathVariable Integer customerId,
			@PathVariable Integer productId,
			@RequestParam Integer quantity) {
		return ResponseEntity.ok(cartService.updateItem(customerId, productId, quantity));
	}
	
	/**
	 * Xóa một sản phẩm khỏi giỏ hàng.
	 *
	 * @param customerId ID của khách hàng
	 * @param productId  ID của sản phẩm cần xóa
	 * @return CartDTO giỏ hàng sau khi xóa
	 */
	@DeleteMapping("/{customerId}/items/{productId}")
	public ResponseEntity<CartDTO> removeItem(
			@PathVariable Integer customerId,
			@PathVariable Integer productId) {
		return ResponseEntity.ok(cartService.removeItem(customerId, productId));
	}
	
	/**
	 * Làm sạch (Xóa toàn bộ sản phẩm) trong giỏ hàng.
	 *
	 * @param customerId ID của khách hàng
	 * @return 204 No Content
	 */
	@DeleteMapping("/{customerId}")
	public ResponseEntity<Void> clearCart(@PathVariable Integer customerId) {
		cartService.clearCart(customerId);
		return ResponseEntity.noContent().build();
	}
}