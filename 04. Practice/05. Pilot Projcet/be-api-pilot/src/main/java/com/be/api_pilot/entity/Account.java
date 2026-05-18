package com.be.api_pilot.entity;

import com.be.api_pilot.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Entity
@Table(name = "accounts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "accountId")
	private Integer accountID;
	
	@Column(name = "accountName")
	private String accountName;
	
	@Column(name = "contactName")
	private String contactName;
	
	private String email;
	private String password;
	private String phone;
	private String address;
	private Role role;
	@Column(name = "isActive")
	private Boolean isActive;
}