package com.training.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.training.model.ResponseDataModel;
import com.training.service.ProductService;

/**
 * This class is used to declare controller related to Product management
 * 
 * @author Red Devil
 * @since 2020-10-10
 */
@Controller
@RequestMapping(value = { "/product" })
public class ProductController {

	@Autowired
	ProductService productService;

	@PostMapping(value = {"/api/search/{pageNumber}"})
	@ResponseBody
	public ResponseDataModel searchApi(@RequestBody Map<String, Object> searchConditions, @PathVariable("pageNumber") int pageNumber) {
		return productService.searchWithConditions(searchConditions, pageNumber);
	}
}
