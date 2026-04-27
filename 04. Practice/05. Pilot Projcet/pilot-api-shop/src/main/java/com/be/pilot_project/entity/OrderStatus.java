package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orderstatus")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderStatus {
	
	@Id
	@Column(name = "Status")
	private Integer status;
	
	@Column(name = "Description", nullable = false)
	private String description;
}
