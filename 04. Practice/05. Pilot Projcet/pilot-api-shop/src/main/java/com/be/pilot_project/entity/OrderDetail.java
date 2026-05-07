package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "orderdetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail {
	
	@EmbeddedId
	private OrderDetailId id;
	
	@ManyToOne
	@MapsId("orderID")
	@JoinColumn(name = "OrderID")
	private Order order;
	
	@ManyToOne
	@MapsId("productID")
	@JoinColumn(name = "ProductID")
	private Product product;
	
	@Column(name = "Quantity")
	private Integer quantity;
	
	@Column(name = "SalePrice")
	private BigDecimal salePrice;
	
	@Embeddable
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class OrderDetailId implements Serializable {
		@Column(name = "OrderID")
		private Integer orderID;
		
		@Column(name = "ProductID")
		private Integer productID;
	}
}
