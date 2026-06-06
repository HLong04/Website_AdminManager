package com.be.api_pilot.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBrandRequest {
	@NotBlank(message = "Tên brand không được để trống")
	private String brandName;
	private String logo;
	private String description;
	private Boolean status = true;
}
