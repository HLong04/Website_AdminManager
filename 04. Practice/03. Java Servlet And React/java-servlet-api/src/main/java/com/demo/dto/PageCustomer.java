package com.demo.dto;

import com.demo.model.Customer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PageCustomer {
	private List<Customer> data;
	private int totalPages;
	private int currentPage;
}

