package com.be.pilot_project.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BrandDTO {
	private Integer brandId;
	private String brandName;
	private String province;
	private String address;
	private String phone;
	private Boolean isActive = true;
	private boolean canDelete;
}
