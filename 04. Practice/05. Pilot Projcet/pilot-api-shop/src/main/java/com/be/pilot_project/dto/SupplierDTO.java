package com.be.pilot_project.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
public class SupplierDTO {
	private Integer supplierId;
	@NotBlank(message = "Tên nhà cung cấp không được để trống")
	private String supplierName;
	private String contactName;
	private String province;
	private String address;
	@Pattern(regexp = "(84|0)[3|5|7|8|9]+[0-9]{8}", message = "Số điện thoại không hợp lệ")
	private String phone;
	@Email(message = "Email không đúng định dạng")
	private String email;
}
