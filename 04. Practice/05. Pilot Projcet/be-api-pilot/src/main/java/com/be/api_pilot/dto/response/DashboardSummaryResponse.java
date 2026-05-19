package com.be.api_pilot.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummaryResponse {
	private long totalProducts;
	private long totalCustomers;
	private long totalBrands;
}
