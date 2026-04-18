package com.demo.model;

import lombok.*;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Customer {
	private int id;
	private String firstName;
	private String lastName;
	private Date birthDate;
	private String email;
	private String phone;
	private String address;
	private String description;
}
