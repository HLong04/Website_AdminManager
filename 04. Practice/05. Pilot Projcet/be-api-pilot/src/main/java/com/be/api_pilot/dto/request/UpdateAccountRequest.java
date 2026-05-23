package com.be.api_pilot.dto.request;

import com.be.api_pilot.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateAccountRequest {
	private Integer accountId;
	@NotBlank(message = "Tên không được để trống")
	private String accountName;
	@NotBlank(message = "Contact không được để trống")
	private String contactName;
	@NotBlank(message = "Email không được để trống")
	@Email(message = "Phải nhập đúng định dạng email")
	private String email;
	@NotBlank(message = "số điện thoại không được bỏ trống")
	private String phone;
	private String address;
	private Role role;
	private Boolean isActive;
}
