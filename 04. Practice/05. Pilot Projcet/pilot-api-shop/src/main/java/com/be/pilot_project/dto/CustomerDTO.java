package com.be.pilot_project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
	private Integer customerId;
	
	@NotBlank(message = "Tên khách hàng không được để trống")
	private String customerName;
	
	@NotBlank(message = "Tên liên hệ không được để trống")
	private String contactName;
	
	private String address;
	private String phone;
	
	@NotBlank(message = "Email không được để trống")
	@Email(message = "Định dạng email không đúng")
	private String email;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String password;
	
	private Boolean isLocked = false;
	private String provinceName;
}
