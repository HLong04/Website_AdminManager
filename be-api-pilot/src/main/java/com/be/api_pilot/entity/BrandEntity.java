package com.be.api_pilot.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "brands")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BrandEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "brandId")
	private Integer brandId;
	@Column(name = "brandName", unique = true, columnDefinition = "VARCHAR(255) COLLATE utf8mb4_unicode_ci")
	private String brandName;
	@Column(name = "logo")
	private String logo;
	@Column(name = "description")
	private String description;
	@Column(name = "status")
	private Boolean status;
}
