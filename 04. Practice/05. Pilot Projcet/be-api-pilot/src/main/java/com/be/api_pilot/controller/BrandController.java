package com.be.api_pilot.controller;

import com.be.api_pilot.dto.request.CreateBrandRequest;
import com.be.api_pilot.dto.request.UpdateBrandRequest;
import com.be.api_pilot.dto.response.BrandResponse;
import com.be.api_pilot.service.IBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("api/brands")
public class BrandController {
	@Autowired
	private IBrandService brandService;

	@PostMapping
	public ResponseEntity<BrandResponse> create(@RequestBody CreateBrandRequest request) {
		BrandResponse brandResponse = brandService.create(request);
		return new ResponseEntity<>(brandResponse, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<Page<BrandResponse>> getAll(Pageable pageable) {
		Page<BrandResponse> brandResponses = brandService.getAll(pageable);
		return ResponseEntity.ok(brandResponses);
	}

<<<<<<< HEAD
	@GetMapping("status")
	public ResponseEntity<Page<BrandResponse>> getAllStatus(Pageable pageable) {
		Page<BrandResponse> brandResponses = brandService.getAllByStatus(pageable);
		return ResponseEntity.ok(brandResponses);
	}

	@GetMapping("sort")
	public ResponseEntity<Page<BrandResponse>> getAllBrandById(Pageable pageable) {
		Page<BrandResponse> brandResponses = brandService.getAllBrandSortId(pageable);
		return ResponseEntity.ok(brandResponses);
=======
	@GetMapping("sort")
	public ResponseEntity<Page<BrandResponse>> getAllBrandById(Pageable pageable) {
		Page<BrandResponse> brandResponses = brandService.getAllBrandSortId(pageable);
		return new ResponseEntity<>(brandResponses, HttpStatus.OK);
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	}

	@GetMapping("search")
	public ResponseEntity<Page<BrandResponse>> search(@RequestParam String brandName, Pageable pageable) {
		Page<BrandResponse> brandResponses = brandService.search(brandName, pageable);
		return ResponseEntity.ok(brandResponses);
	}

	@GetMapping("{id}")
	public ResponseEntity<BrandResponse> getById(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(brandService.getById(id));
	}

	@PutMapping("{id}")
	public ResponseEntity<BrandResponse> update(@PathVariable("id") Integer id, @RequestBody UpdateBrandRequest request) {
		return ResponseEntity.ok(brandService.update(id, request));
	}

	@DeleteMapping("{id}")
	public ResponseEntity<Boolean> delete(@PathVariable Integer id) {
		return ResponseEntity.ok(brandService.delete(id));
	}

	@PostMapping("/upload")
	public ResponseEntity<String> uploadPhoto(@RequestParam("file") MultipartFile file) throws IOException {
		String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
		Path uploadPath = Paths.get("uploads/brands/");

		if (!Files.exists(uploadPath))
			Files.createDirectories(uploadPath); // tạo folder nếu chưa có

		Files.copy(file.getInputStream(), uploadPath.resolve(fileName));
		return ResponseEntity.ok(fileName);
	}
}
