package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.request.UpdateProductRequest;
import com.be.api_pilot.dto.response.ProductResponse;
import com.be.api_pilot.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("api/products")
public class ProductController {
	
	@Autowired
	private IProductService productService;
	
	@GetMapping
	public ResponseEntity<Page<ProductResponse>> getAll(Pageable pageable) {
		Page<ProductResponse> products = productService.getAll(pageable);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	@GetMapping("search")
	public ResponseEntity<Page<ProductResponse>> search(@RequestParam(required = false) String productName,
														@RequestParam(required = false) BigDecimal minPrice,
														@RequestParam(required = false) BigDecimal maxPrice,
														@RequestParam(required = false) Integer brandId,
														Pageable pageable) {
		Page<ProductResponse> products = productService.search(productName, minPrice, maxPrice, brandId, pageable);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ProductResponse> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(productService.getById(id));
	}
	
	@PostMapping
	public ResponseEntity<ProductResponse> create(@RequestBody CreateProductRequest request) {
		ProductResponse productResponse = productService.create(request);
		return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<ProductResponse> update(@PathVariable Integer id, @RequestBody UpdateProductRequest request) {
		ProductResponse productResponse = productService.update(id, request);
		return ResponseEntity.ok(productResponse);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Boolean> delete(@PathVariable Integer id) {
		return ResponseEntity.ok(productService.delete(id));
	}
	
	@PostMapping("/upload")
	public ResponseEntity<String> uploadPhoto(@RequestParam("file") MultipartFile file) throws IOException {
		String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
		Path uploadPath = Paths.get("uploads/products/");
		
		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath); // tạo folder nếu chưa có
		}
		Files.copy(file.getInputStream(), uploadPath.resolve(fileName));
		return ResponseEntity.ok(fileName);// trả về tên file cho FE
	}
}
