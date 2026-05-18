package com.be.api_pilot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "invalidated_tokens")
@Builder
public class InvalidatedToken {
	@Id
	private String jwtId;
	private Date expiryTime;
}
