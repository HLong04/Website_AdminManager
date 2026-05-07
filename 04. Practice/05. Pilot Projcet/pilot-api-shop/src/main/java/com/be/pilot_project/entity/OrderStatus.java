package com.be.pilot_project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orderstatus")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatus {
	
	@Id
	@Column(name = "Status")
	private Integer status;
	
	@Column(name = "Description", nullable = false)
	private String description;
}
