package com.be.pilot_project.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VoucherDTO {
	private Integer voucherId;
	
	@NotBlank(message = "Mã Voucher không được để trống")
	private String voucherCode;
	
	@Min(value = 0, message = "Phần trăm giảm không được âm")
	private BigDecimal discountPercent;
	
	@Min(value = 0, message = "Số tiền giảm không được âm")
	private BigDecimal discountAmount;
	
	@NotNull(message = "Ngày bắt đầu không được để trống")
	private LocalDateTime startDate;
	
	@NotNull(message = "Ngày kết thúc không được để trống")
	@Future(message = "Ngày kết thúc phải ở trong tương lai")
	private LocalDateTime endDate;
	
	@Min(value = 1, message = "Giới hạn sử dụng phải lớn hơn 0")
	private Integer usageLimit;
	
	private Integer usedCount = 0;
	private Boolean isActive = true;
}
