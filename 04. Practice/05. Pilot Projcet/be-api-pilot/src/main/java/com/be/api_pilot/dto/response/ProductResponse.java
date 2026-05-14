package com.be.api_pilot.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {
	private Integer productId;
	private String productName;
	private String description;
	private BrandResponse brand;
	private String photo;
	private BigDecimal price;
	private Integer quantity;
	private Boolean isActive;
}
