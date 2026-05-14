package com.be.api_pilot.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BrandResponse {
	private Integer brandId;
	private String brandName;
	private String logo;
	private String description;
	private Boolean status;
}
