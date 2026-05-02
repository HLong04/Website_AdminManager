package com.be.pilot_project.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FormChangePassword {
	private String oldPassword;
	private String newPassword;
	private String confirmPassword;
}
