package com.be.api_pilot.dto.response;

import com.be.api_pilot.enums.Role;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountResponse {
	private Integer accountId;
	private String accountName;
	private String contactName;
	private String email;
	private String phone;
	private String address;
	private Role role;
	private Boolean isActive;
}
