package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "branches")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Branch {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "BranchID")
	private Integer branchID;
	
	@Column(name = "BranchName", nullable = false)
	private String branchName;
	
	@Column(name = "Province")
	private String province;
	
	@Column(name = "Address", nullable = false)
	private String address;
	
	@Column(name = "Phone")
	private String phone;
	
	@Column(name = "IsActive", nullable = false)
	private Boolean isActive = true;
}