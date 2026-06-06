package com.be.api_pilot.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class UpdateProductRequest {
	private Integer productId;
	@NotBlank(message = "Tên sản phẩm không được để trống")
	private String productName;
	private String description;
	@NotNull
	private Integer brandId;
	private String photo;
	@NotNull(message = "Giá không được để trống")
	private BigDecimal price;
	@NotNull(message = "Số lượng sản phẩm không được để trống")
	@Min( value = 1, message = "số lượng phải lớn hơn 0")
	private Integer quantity;
	private Boolean isActive;
}
