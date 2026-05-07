package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "OrderID")
	private Integer orderID;
	
	@Column(name = "OrderTime")
	private LocalDateTime orderTime;
	
	@Column(name = "DeliveryProvince")
	private String deliveryProvince;
	
	@Column(name = "DeliveryAddress")
	private String deliveryAddress;
	
	@Column(name = "AcceptTime")
	private LocalDateTime acceptTime;
	
	@Column(name = "ShippedTime")
	private LocalDateTime shippedTime;
	
	@Column(name = "FinishedTime")
	private LocalDateTime finishedTime;
	
	@Column(name = "DiscountAmount", nullable = false)
	private BigDecimal discountAmount = BigDecimal.ZERO;
	
	@ManyToOne
	@JoinColumn(name = "CustomerID")
	private Customer customer;
	
	@ManyToOne
	@JoinColumn(name = "Status")
	private OrderStatus orderStatus;
	
	@ManyToOne
	@JoinColumn(name = "BranchID")
	private Brand brand;
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	private List<OrderDetail> orderDetails;
}
