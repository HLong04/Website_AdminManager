package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.OrderDTO;
import com.be.pilot_project.entity.*;
import com.be.pilot_project.mapper.OrderMapper;
import com.be.pilot_project.repository.*;
import com.be.pilot_project.service.interfaces.IOrderService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {
	
	private final OrderRepository orderRepository;
	private final OrderDetailRepository orderDetailRepository;
	private final OrderStatusRepository orderStatusRepository;
	private final ProductRepository productRepository;
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final VoucherRepository voucherRepository;
	private final OrderMapper orderMapper;
	
	// Hằng số trạng thái — khớp với dữ liệu DB
	private static final int STATUS_NEW = 1;
	private static final int STATUS_ACCEPTED = 2;
	private static final int STATUS_SHIPPED = 3;
	private static final int STATUS_FINISHED = 4;
	private static final int STATUS_REJECTED = -2;
	private static final int STATUS_CANCELLED = -1;
	
	// ĐỌC
	
	@Override
	@Transactional(readOnly = true)
	public Page<OrderDTO> getAll(Pageable pageable) {
		return orderRepository.findAll(pageable).map(orderMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<OrderDTO> search(
			String keyword,
			Integer customerId,
			Integer status,
			LocalDateTime fromDate,
			LocalDateTime toDate,
			Pageable pageable) {
		return orderRepository
				.searchOrdersWithFilters(keyword, customerId, status, fromDate, toDate, pageable)
				.map(orderMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public OrderDTO getById(Integer id) {
		return orderMapper.toDto(findOrThrow(id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public OrderDTO getDetail(Integer id) {
		Order order =
				orderRepository
						.findByIdWithDetails(id)
						.orElseThrow(() -> new EntityNotFoundException("Đơn hàng không tồn tại với id: " + id));
		return toOrderDTOWithSubTotal(order);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<OrderDTO> getByCustomer(Integer customerId) {
		return orderRepository.findByCustomer_CustomerID(customerId).stream()
				.map(orderMapper::toDto)
				.toList();
	}
	
	// TẠO ĐƠN HÀNG TỪ GIỎ HÀNG
	@Override
	public OrderDTO createFromCart(
			Integer customerId, String deliveryProvince, String deliveryAddress, String voucherCode) {
		// Lấy giỏ hàng
		Cart cart =
				cartRepository
						.findByCustomer_CustomerID(customerId)
						.orElseThrow(() -> new EntityNotFoundException("Giỏ hàng trống"));
		
		List<CartItem> cartItems = cartItemRepository.findByCart_CartID(cart.getCartID());
		if (cartItems.isEmpty()) {
			throw new IllegalStateException("Giỏ hàng không có sản phẩm");
		}
		for (CartItem item : cartItems) {
			if (item.getProduct().getStockQuantity() < item.getQuantity()) {
				throw new IllegalStateException(
						"Sản phẩm "
						+ item.getProduct().getProductName()
						+ " không đủ tồn kho — hiện có: "
						+ item.getProduct().getStockQuantity());
			}
		}
		// Tính giảm giá từ voucher nếu có
		BigDecimal discountAmount = BigDecimal.ZERO;
		if (voucherCode != null && !voucherCode.isBlank()) {
			Voucher voucher =
					voucherRepository
							.findByVoucherCode(voucherCode)
							.orElseThrow(
									() -> new EntityNotFoundException("Mã voucher không tồn tại: " + voucherCode));
			if (voucher.getStartDate() != null && voucher.getStartDate().isBefore(LocalDateTime.now())) {
				throw new IllegalStateException("Voucher đã hết hạn");
			}
			discountAmount = calculateDiscount(voucher, cartItems);
			// Tăng usedCount
			voucher.setUsedCount(voucher.getUsedCount() + 1);
			voucherRepository.save(voucher);
		}
		
		// Tạo đơn hàng
		Order order = new Order();
		order.setOrderTime(LocalDateTime.now());
		order.setDeliveryProvince(deliveryProvince);
		order.setDeliveryAddress(deliveryAddress);
		order.setDiscountAmount(discountAmount);
		order.setOrderStatus(findStatusOrThrow(STATUS_NEW));
		
		Customer customer = new Customer();
		customer.setCustomerID(customerId);
		order.setCustomer(customer);
		
		Order savedOrder = orderRepository.save(order);
		
		// Tạo OrderDetail từ CartItem
		List<OrderDetail> details =
				cartItems.stream()
						.map(
								item -> {
									OrderDetail detail = new OrderDetail();
									detail.setId(
											new OrderDetail.OrderDetailId(
													savedOrder.getOrderID(), item.getProduct().getProductID()));
									detail.setOrder(savedOrder);
									detail.setProduct(item.getProduct());
									detail.setQuantity(item.getQuantity());
									detail.setSalePrice(item.getProduct().getPrice()); // chốt giá tại thời điểm đặt
									return detail;
								})
						.toList();
		
		orderDetailRepository.saveAll(details);
		
		// Xóa giỏ hàng sau khi đặt thành công
		cartItemRepository.deleteByCart_CartID(cart.getCartID());
		
		return toOrderDTOWithSubTotal(
				orderRepository.findByIdWithDetails(savedOrder.getOrderID()).orElseThrow());
	}
	
	// CUSTOMER HỦY ĐƠN
	@Override
	public OrderDTO cancel(Integer orderId) {
		Order order = findOrThrow(orderId);
		
		if (order.getOrderStatus().getStatus() != STATUS_NEW) {
			throw new IllegalStateException(
					"Chỉ có thể hủy đơn hàng ở trạng thái mới — trạng thái hiện tại: "
					+ order.getOrderStatus().getDescription());
		}
		
		order.setOrderStatus(findStatusOrThrow(STATUS_CANCELLED));
		return orderMapper.toDto(orderRepository.save(order));
	}
	
	// ADMIN XỬ LÝ ĐƠN
	@Override
	public OrderDTO accept(Integer orderId) {
		Order order = findOrThrow(orderId);
		validateTransition(order, STATUS_NEW, "chấp nhận");
		
		// Trừ tồn kho
		for (OrderDetail detail : orderDetailRepository.findByOrder_OrderID(orderId)) {
			Product product = detail.getProduct();
			if (product.getStockQuantity() < detail.getQuantity()) {
				throw new IllegalStateException(
						"Tồn kho không đủ cho sản phẩm: " + product.getProductName());
			}
			product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
			productRepository.save(product);
		}
		
		order.setOrderStatus(findStatusOrThrow(STATUS_ACCEPTED));
		order.setAcceptTime(LocalDateTime.now());
		return orderMapper.toDto(orderRepository.save(order));
	}
	
	@Override
	public OrderDTO ship(Integer orderId) {
		Order order = findOrThrow(orderId);
		validateTransition(order, STATUS_ACCEPTED, "giao vận chuyển");
		
		order.setOrderStatus(findStatusOrThrow(STATUS_SHIPPED));
		order.setShippedTime(LocalDateTime.now());
		return orderMapper.toDto(orderRepository.save(order));
	}
	
	@Override
	public OrderDTO finish(Integer orderId) {
		Order order = findOrThrow(orderId);
		validateTransition(order, STATUS_SHIPPED, "hoàn tất");
		
		order.setOrderStatus(findStatusOrThrow(STATUS_FINISHED));
		order.setFinishedTime(LocalDateTime.now());
		return orderMapper.toDto(orderRepository.save(order));
	}
	
	@Override
	public OrderDTO reject(Integer orderId) {
		Order order = findOrThrow(orderId);
		validateTransition(order, STATUS_NEW, "từ chối");
		
		order.setOrderStatus(findStatusOrThrow(STATUS_REJECTED));
		return orderMapper.toDto(orderRepository.save(order));
	}
	
	// HELPER
	
	private Order findOrThrow(Integer id) {
		return orderRepository
				.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Đơn hàng không tồn tại với id: " + id));
	}
	
	private OrderStatus findStatusOrThrow(Integer status) {
		return orderStatusRepository
				.findById(status)
				.orElseThrow(() -> new EntityNotFoundException("Trạng thái không tồn tại: " + status));
	}
	
	// Kiểm tra chuyển trạng thái hợp lệ
	private void validateTransition(Order order, int requiredStatus, String action) {
		if (order.getOrderStatus().getStatus() != requiredStatus) {
			throw new IllegalStateException(
					"Không thể "
					+ action
					+ " đơn hàng — trạng thái hiện tại: "
					+ order.getOrderStatus().getDescription());
		}
	}
	
	// Tính giảm giá từ voucher
	private BigDecimal calculateDiscount(Voucher voucher, List<CartItem> items) {
		BigDecimal total =
				items.stream()
						.map(i -> i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
						.reduce(BigDecimal.ZERO, BigDecimal::add);
		
		if (voucher.getDiscountPercent() != null
			&& voucher.getDiscountPercent().compareTo(BigDecimal.ZERO) > 0) {
			return total
					.multiply(voucher.getDiscountPercent())
					.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
		}
		
		if (voucher.getDiscountAmount() != null
			&& voucher.getDiscountAmount().compareTo(BigDecimal.ZERO) > 0) {
			// Không giảm quá tổng tiền
			return voucher.getDiscountAmount().min(total);
		}
		
		return BigDecimal.ZERO;
	}
	
	// Map kèm subTotal cho từng OrderDetail
	private OrderDTO toOrderDTOWithSubTotal(Order order) {
		OrderDTO dto = orderMapper.toDto(order);
		if (dto.getOrderDetails() != null) {
			dto.getOrderDetails()
					.forEach(
							detail -> {
								if (detail.getSalePrice() != null && detail.getQuantity() != null) {
									detail.setSubTotal(
											detail.getSalePrice().multiply(BigDecimal.valueOf(detail.getQuantity())));
								}
							});
		}
		return dto;
	}
}
