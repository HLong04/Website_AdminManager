package com.be.api_pilot.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "productId")
	private Integer productID;
	
	@Column(name = "productName", unique = true, columnDefinition = "VARCHAR(255) COLLATE utf8mb4_unicode_ci")
	private String productName;
	
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "brandId")
	private BrandEntity brand;
	
	private String photo;
	private BigDecimal price;
	private Integer quantity;
	
	@Column(name = "isActive")
	private Boolean isActive;
}
