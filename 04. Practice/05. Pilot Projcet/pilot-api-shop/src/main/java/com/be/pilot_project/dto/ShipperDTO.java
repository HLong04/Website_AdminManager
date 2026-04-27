package com.be.pilot_project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
	@Pattern(regexp = "(84|0)[3|5|7|8|9]+[0-9]{8}", message = "Số điện thoại không hợp lệ")
	private String phone;
}
