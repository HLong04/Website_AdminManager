package com.be.api_pilot.dto.request;

import com.be.api_pilot.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateAccountRequest {
	@NotBlank(message = "Tên không được để trống")
	private String accountName;
	@NotBlank(message = "Contact không được để trống")
	private String contactName;
	@NotBlank(message = "Không được để password trống")
	@Size(min = 6, message = "Password phải từ 6 kí tự trở lên!")
	private String password;
	@Email(message = "Phải nhập đúng định dạng email")
	private String email;
	@NotBlank(message = "số điện thoại không được bỏ trống")
	private String phone;
	private String address;
	private Role role;
	private Boolean isActive = true;
}
