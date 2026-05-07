package com.be.pilot_project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
	private Integer employeeId;
	private String fullName;
	private LocalDate birthDate;
	private String address;
	private String phone;
	private String email;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Size(min = 6, message = "Password must be at least 8 characters")
	private String password;
	
	private String photo;
	private Boolean isWorking = true;
	private String roleNames;
}
