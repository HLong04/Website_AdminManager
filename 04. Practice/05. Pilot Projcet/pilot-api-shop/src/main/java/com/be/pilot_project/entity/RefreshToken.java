package com.be.pilot_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "RefreshTokens")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefreshToken {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "Token", nullable = false, unique = true)
	private String token;
	
	@Column(name = "Username", nullable = false)
	private String username;  // ← thêm
	
	@Column(name = "Role", nullable = false)
	private String role;      // ← thêm
	
	@Column(name = "ExpiryDate", nullable = false)
	private Instant expiryDate;
	
	@Column(name = "IsRevoked")
	private Boolean isRevoked = false;
	
	@Column(name = "CreatedAt")
	private Instant createdAt = Instant.now();
}