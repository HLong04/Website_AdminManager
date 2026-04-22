package com.demo.controller;

import com.demo.model.Customer;
import com.demo.dto.PageCustomer;
import com.demo.service.CustomerService;
import com.demo.service.impl.CustomerServiceImpl;
import com.google.gson.Gson;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.text.ParseException;

@WebServlet(name = "customerServlet", value = "/api/customers")
public class CustomerServlet extends HttpServlet {
	
	private final CustomerService customerService = new CustomerServiceImpl();
	private final Gson gson = new Gson();
	private final int limit = 10;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		response.setContentType("application/json");
		String idParam = request.getParameter("id");
		String keyword = request.getParameter("keyword");
		String pageParam = request.getParameter("page");
		int page = pageParam != null ? Integer.parseInt(pageParam) : 1;
		PrintWriter out = response.getWriter();
		try {
			if (idParam != null) {
				int id = Integer.parseInt(idParam);
				Customer customer = customerService.getCustomerById(id);
				out.print(gson.toJson(customer));
			} else if (keyword != null && !keyword.isEmpty()) {
				PageCustomer pageCustomer = customerService.searchCustomerByPage(keyword, page, limit);
				out.print(gson.toJson(pageCustomer));
			} else {
				PageCustomer pageCustomer = customerService.getCustomersByPage(page, limit);
				out.print(gson.toJson(pageCustomer));
			}
		} catch (SQLException e) {
			response.setStatus(500);
			out.print("{\"error\": \"Server error\"}");
			e.printStackTrace();
		}
		out.flush();
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		String action = request.getParameter("action");
		try {
			if (action.equals("add")) {
				Customer customer = buildCustomerFromRequest(request);
				customerService.addNewCustomer(customer);
				
			} else if (action.equals("edit")) {
				Customer customer = buildCustomerFromRequest(request);
				customer.setId(Integer.parseInt(request.getParameter("id")));
				customerService.updateCustomer(customer);
				
			} else if (action.equals("delete")) {
				customerService.deleteCustomer(Integer.parseInt(request.getParameter("id")));
			}
			response.getWriter().print("{\"success\": true}");
			
		} catch (SQLException e) {
			response.setStatus(500);
			response.getWriter().print("{\"success\": false}");
			throw new RuntimeException(e);
		}
	}
	
	private Customer buildCustomerFromRequest(HttpServletRequest request) {
		Customer customer = new Customer();
		customer.setFirstName(request.getParameter("firstName"));
		customer.setLastName(request.getParameter("lastName"));
		customer.setEmail(request.getParameter("email"));
		customer.setPhone(request.getParameter("phone"));
		customer.setAddress(request.getParameter("address"));
		customer.setDescription(request.getParameter("description"));
		
		String birthDateStr = request.getParameter("birthDate");
		if (birthDateStr != null && !birthDateStr.isEmpty()) {
			try {
				customer.setBirthDate(new SimpleDateFormat("yyyy-MM-dd").parse(birthDateStr));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return customer;
	}
	
}