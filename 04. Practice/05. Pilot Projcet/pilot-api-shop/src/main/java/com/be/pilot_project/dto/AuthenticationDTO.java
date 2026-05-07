package com.be.pilot_project.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthenticationDTO {
	private String username;
	private String password;
	private Boolean authenticated;
	private String token;
	private String refreshToken;
	private String role;
}
