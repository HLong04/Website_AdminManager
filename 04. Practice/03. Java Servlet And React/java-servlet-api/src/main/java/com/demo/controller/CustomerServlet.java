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
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.List;

@WebServlet(name = "customerServlet", value = "/api/customers")
public class CustomerServlet extends HttpServlet {
	
	private final CustomerService customerService = new CustomerServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		String idParam = request.getParameter("id");
		String keyword = request.getParameter("keyword");

		Gson gson = new Gson();
		PrintWriter out = response.getWriter();
		
		try {
			if (idParam != null) {
				int id = Integer.parseInt(idParam);
				Customer customer = customerService.getCustomerById(id);
				out.print(gson.toJson(customer));
			}else if(keyword != null) {
				List<Customer> listCustomer = customerService.searchCustomer(keyword);
				out.print(gson.toJson(listCustomer));
			} 
			else {
				List<Customer> listCustomer = customerService.getAllCustomer();
				out.print(gson.toJson(listCustomer));
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		out.flush();
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		String action = request.getParameter("action");
		try {
			if (action.equals("add")) {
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
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						customer.setBirthDate(sdf.parse(birthDateStr));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				
				customerService.addNewCustomer(customer);
				
			} else if (action.equals("edit")) {
				Customer customer = new Customer();
				customer.setId(Integer.parseInt(request.getParameter("id")));
				customer.setFirstName(request.getParameter("firstName"));
				customer.setLastName(request.getParameter("lastName"));
				customer.setEmail(request.getParameter("email"));
				customer.setPhone(request.getParameter("phone"));
				customer.setAddress(request.getParameter("address"));
				customer.setDescription(request.getParameter("description"));
				
				String birthDateStr = request.getParameter("birthDate");
				if (birthDateStr != null && !birthDateStr.isEmpty()) {
					try {
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						customer.setBirthDate(sdf.parse(birthDateStr));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				
				customerService.updateCustomer(customer);
				
			} else if (action.equals("delete")) {
				int id = Integer.parseInt(request.getParameter("id"));
				customerService.deleteCustomer(id);
			}
			
			response.getWriter().print("{\"success\": true}");
			
		} catch (SQLException e) {
			response.getWriter().print("{\"success\": false}");
			throw new RuntimeException(e);
		}
	}
}