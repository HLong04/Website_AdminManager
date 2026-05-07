package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "brands")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Brand {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "BrandID")
	private Integer brandID;
	
	@Column(name = "BrandName", nullable = false)
	private String brandName;
	
	@Column(name = "Province")
	private String province;
	
	@Column(name = "Address", nullable = false)
	private String address;
	
	@Column(name = "Phone")
	private String phone;
	
	@Column(name = "IsActive", nullable = false)
	private Boolean isActive = true;
}
