package com.be.pilot_project.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShipperDTO {
	private Integer shipperId;
	
	@NotBlank(message = "Tên người giao hàng không được để trống")
	private String shipperName;
	
	@NotBlank(message = "Số điện thoại không được để trống")
	private String phone;
}
