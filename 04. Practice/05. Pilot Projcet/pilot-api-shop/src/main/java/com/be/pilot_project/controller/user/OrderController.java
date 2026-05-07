package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.OrderDTO;
import com.be.pilot_project.service.interfaces.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final IOrderService orderService;
	
	/**
	 * Xem danh sách đơn hàng của khách hàng.
	 *
	 * @param customerId ID khách hàng
	 * @return danh sách đơn hàng
	 */
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<OrderDTO>> getByCustomer(@PathVariable Integer customerId) {
		return ResponseEntity.ok(orderService.getByCustomer(customerId));
	}
	
	/**
	 * Xem chi tiết 1 đơn hàng.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO đầy đủ
	 */
	@GetMapping("/{id}")
	public ResponseEntity<OrderDTO> getDetail(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.getDetail(id));
	}
	
	/**
	 * Đặt hàng từ giỏ hàng.
	 *
	 * @param customerId       ID khách hàng
	 * @param deliveryProvince tỉnh/thành giao hàng
	 * @param deliveryAddress  địa chỉ giao hàng
	 * @param voucherCode      mã voucher (tuỳ chọn)
	 * @return OrderDTO vừa tạo, status 201
	 */
	@PostMapping
	public ResponseEntity<OrderDTO> createFromCart(
			@RequestParam Integer customerId,
			@RequestParam String deliveryProvince,
			@RequestParam String deliveryAddress,
			@RequestParam(required = false) String voucherCode) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(
						orderService.createFromCart(
								customerId, deliveryProvince, deliveryAddress, voucherCode));
	}
	
	/**
	 * Khách hàng hủy đơn hàng.
	 *
	 * @param id ID đơn hàng cần hủy
	 * @return OrderDTO sau khi hủy
	 */
	@PatchMapping("/{id}/cancel")
	public ResponseEntity<OrderDTO> cancel(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.cancel(id));
	}
}
