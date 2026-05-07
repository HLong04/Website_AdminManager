package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.OrderDTO;
import com.be.pilot_project.service.interfaces.IOrderService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin/orders")
@RequiredArgsConstructor
public class AdminOrderController {
	
	private final IOrderService orderService;
	
	/**
	 * Lấy danh sách tất cả đơn hàng, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách đơn hàng phân trang
	 */
	@GetMapping
	@PreAuthorize("hasAnyRole('Admin', 'Manager', 'Employee')")
	public ResponseEntity<Page<OrderDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(orderService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm đơn hàng theo nhiều điều kiện, có phân trang.
	 *
	 * @param keyword    từ khóa tìm kiếm
	 * @param customerId ID khách hàng
	 * @param status     trạng thái đơn hàng
	 * @param fromDate   từ ngày
	 * @param toDate     đến ngày
	 * @param page       số trang (mặc định 1)
	 * @param size       số phần tử mỗi trang (mặc định 20)
	 * @return danh sách đơn hàng phân trang
	 */
	@GetMapping("/search")
	@PreAuthorize("hasAnyRole('Admin', 'Manager', 'Employee')")
	public ResponseEntity<Page<OrderDTO>> search(
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) Integer customerId,
			@RequestParam(required = false) Integer status,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
			LocalDateTime fromDate,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
			LocalDateTime toDate,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(
				orderService.search(keyword, customerId, status, fromDate, toDate, pageable));
	}
	
	/**
	 * Lấy thông tin cơ bản 1 đơn hàng theo ID.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO
	 */
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('Admin', 'Manager', 'Employee')")
	public ResponseEntity<OrderDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.getById(id));
	}
	
	/**
	 * Lấy thông tin chi tiết đơn hàng kèm danh sách sản phẩm.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO đầy đủ
	 */
	@GetMapping("/{id}/detail")
	@PreAuthorize("hasAnyRole('Admin', 'Manager', 'Employee')")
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
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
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
	 * Chấp nhận đơn hàng — trừ tồn kho.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO sau khi cập nhật
	 */
	@PatchMapping("/{id}/accept")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<OrderDTO> accept(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.accept(id));
	}
	
	/**
	 * Chuyển đơn hàng sang trạng thái đang giao.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO sau khi cập nhật
	 */
	@PatchMapping("/{id}/ship")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<OrderDTO> ship(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.ship(id));
	}
	
	/**
	 * Hoàn tất đơn hàng.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO sau khi cập nhật
	 */
	@PatchMapping("/{id}/finish")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<OrderDTO> finish(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.finish(id));
	}
	
	/**
	 * Từ chối đơn hàng.
	 *
	 * @param id ID đơn hàng
	 * @return OrderDTO sau khi cập nhật
	 */
	@PatchMapping("/{id}/reject")
	@PreAuthorize("hasAnyRole('Admin', 'Employee')")
	public ResponseEntity<OrderDTO> reject(@PathVariable Integer id) {
		return ResponseEntity.ok(orderService.reject(id));
	}
}
