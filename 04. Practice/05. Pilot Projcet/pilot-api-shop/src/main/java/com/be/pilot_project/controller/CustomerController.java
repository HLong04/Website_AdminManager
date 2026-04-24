package com.be.pilot_project.controller;

import com.be.pilot_project.entity.Customer;
import com.be.pilot_project.service.CustomerService;
import com.be.pilot_project.service.impl.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	@Autowired
	private CustomerServiceImpl customerServiceImpl;
	
	@GetMapping()
	public List<Customer> getAllCustomers(){
		return customerServiceImpl.findAll();
	}
}
