package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "productphotos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductPhoto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PhotoID")
	private Long photoID;
	
	@ManyToOne
	@JoinColumn(name = "ProductID", nullable = false)
	private Product product;
	
	@Column(name = "Photo", nullable = false)
	private String photo;
	
	@Column(name = "Description")
	private String description;
	
	@Column(name = "DisplayOrder")
	private Integer displayOrder;
	
	@Column(name = "IsHidden")
	private Boolean isHidden = false;
}
