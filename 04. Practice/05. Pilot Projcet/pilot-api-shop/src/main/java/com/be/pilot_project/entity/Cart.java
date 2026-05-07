package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CartID")
	private Integer cartID;
	
	@OneToOne
	@JoinColumn(name = "CustomerID", unique = true, nullable = false)
	private Customer customer;
	
	@Column(name = "CreatedTime")
	private LocalDateTime createdTime = LocalDateTime.now();
	
	@Column(name = "UpdatedTime")
	private LocalDateTime updatedTime;
	
	@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CartItem> items;
}
