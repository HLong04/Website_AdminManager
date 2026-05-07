package com.be.pilot_project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CustomerID")
	private Integer customerID;
	
	@Column(name = "CustomerName", nullable = false)
	private String customerName;
	
	@Column(name = "ContactName", nullable = false)
	private String contactName;
	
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
	
	@Column(name = "IsLocked")
	private Boolean isLocked = false;
	
	@ManyToOne
	@JoinColumn(name = "Province")
	private Province province;
}
