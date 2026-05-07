package com.be.pilot_project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EmployeeID")
	private Integer employeeID;
	
	@Column(name = "FullName", nullable = false)
	private String fullName;
	
	@Column(name = "BirthDate")
	private LocalDate birthDate;
	
	@Column(name = "Address")
	private String address;
	
	@Column(name = "Phone")
	private String phone;
	
	@Column(name = "Email", nullable = false, unique = true, length = 50)
	@NotBlank(message = "Email không được để trống")
	@Email(message = "Định dạng email không đúng")
	private String email;
	
	@Column(name = "Password")
	private String password;
	
	@Column(name = "Photo")
	private String photo;
	
	@Column(name = "IsWorking")
	private Boolean isWorking = true;
	
	@Column(name = "RoleNames")
	private String roleNames;
}
