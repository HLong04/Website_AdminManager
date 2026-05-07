package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vouchers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Voucher {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "VoucherID")
	private Integer voucherID;
	
	@Column(name = "VoucherCode", unique = true, nullable = false)
	private String voucherCode;
	
	@Column(name = "DiscountPercent")
	private java.math.BigDecimal discountPercent;
	
	@Column(name = "DiscountAmount")
	private java.math.BigDecimal discountAmount;
	
	@Column(name = "StartDate")
	private java.time.LocalDateTime startDate;
	
	@Column(name = "EndDate")
	private java.time.LocalDateTime endDate;
	
	@Column(name = "UsageLimit")
	private Integer usageLimit;
	
	@Column(name = "UsedCount")
	private Integer usedCount = 0;
	
	@Column(name = "IsActive")
	private Boolean isActive = true;
}
