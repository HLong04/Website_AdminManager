package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ProductID")
	private Integer productID;
	
	@Column(name = "ProductName", nullable = false)
	private String productName;
	
	@Column(name = "ProductDescription", columnDefinition = "TEXT")
	private String productDescription;
	
	@Column(name = "Unit")
	private String unit;
	
	@Column(name = "Price")
	private BigDecimal price;
	
	@Column(name = "Photo")
	private String photo;
	
	@Column(name = "IsSelling")
	private Boolean isSelling;
	
	@ManyToOne
	@JoinColumn(name = "CategoryID")
	private Category category;
	
	@ManyToOne
	@JoinColumn(name = "SupplierID")
	private Supplier supplier;
	
	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
	private List<ProductPhoto> photos;
	
	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
	private List<ProductAttribute> attributes;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "BrandID")
	private Brand brand;
	
	@Column(name = "StockQuantity", nullable = false) // thêm
	private Integer stockQuantity = 0;
}
