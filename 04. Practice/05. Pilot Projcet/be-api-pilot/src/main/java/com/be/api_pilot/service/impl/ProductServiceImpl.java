package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.request.UpdateProductRequest;
import com.be.api_pilot.dto.response.ProductResponse;
import com.be.api_pilot.entity.BrandEntity;
import com.be.api_pilot.entity.ProductEntity;
import com.be.api_pilot.exception.AppException;
import com.be.api_pilot.exception.ErrorCode;
import com.be.api_pilot.mapper.ProductMapper;
import com.be.api_pilot.repository.BrandRepository;
import com.be.api_pilot.repository.ProductRepository;
import com.be.api_pilot.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private ProductMapper productMapper;
	
	@Override
	public Page<ProductResponse> search(String productName, BigDecimal minPrice, BigDecimal maxPrice, Integer brandId, Pageable pageable) {
		Page<ProductEntity> products = productRepository.search(productName, brandId, minPrice, maxPrice, pageable);
		return products.map(productMapper::toResponse);
	}
	
	@Override
	public Page<ProductResponse> getAll(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(Sort.Direction.DESC, "productID")
		);
		Page<ProductEntity> products = productRepository.findAll(sortedPageable);
		return products.map(productMapper::toResponse);
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse getById(Integer id) {
		ProductEntity productEntity = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
		return productMapper.toResponse(productEntity);
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse create(CreateProductRequest request) {
		System.out.println("Request: " + request);
		BrandEntity brandId = brandRepository.findById(request.getBrandId()).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		
		ProductEntity productEntity = productMapper.toEntity(request);
		productEntity.setBrand(brandId);
		System.out.println("Product found: " + productEntity);
		return productMapper.toResponse(productRepository.save(productEntity));
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse update(Integer id, UpdateProductRequest request) {
		System.out.println("ID: " + id);
		System.out.println("Request: " + request);
		ProductEntity productEntity = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
		BrandEntity brandId = brandRepository.findById(request.getBrandId()).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		System.out.println("Product found: " + productEntity); // ← xem product từ DB
		
		productEntity.setProductName(request.getProductName());
		productEntity.setPrice(request.getPrice());
		productEntity.setPhoto(request.getPhoto());
		productEntity.setDescription(request.getDescription());
		productEntity.setBrand(brandId);
		productEntity.setIsActive(request.getIsActive());
		productEntity.setQuantity(request.getQuantity());
		
		return productMapper.toResponse(productRepository.save(productEntity));
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public Boolean delete(Integer id) {
		ProductEntity productEntity = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
		productRepository.delete(productEntity);
		return true;
	}
}
