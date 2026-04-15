package com.demo.controller;

import com.demo.model.Customer;
import com.demo.service.CustomerService;
import com.demo.service.CustomerServiceImpl;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "customerServlet", value = "/customer")
public class CustomerServlet extends HttpServlet {
	
	private final CustomerService customerService = new CustomerServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		List<Customer> listCustomer = null;
		try {
			listCustomer = customerService.getAllCustomer();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		Gson gson = new Gson();
		String jsonResult = gson.toJson(listCustomer);
		
		PrintWriter out = response.getWriter();
		out.print(jsonResult);
		out.flush();
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		doGet(request, response);
	}
}