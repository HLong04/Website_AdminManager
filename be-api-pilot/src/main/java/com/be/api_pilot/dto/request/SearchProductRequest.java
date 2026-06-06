package com.be.api_pilot.dto.request;

import lombok.*;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchProductRequest {
	private String productName;
	private Integer brandId;
	private BigDecimal minPrice;
	private BigDecimal maxPrice;
}
