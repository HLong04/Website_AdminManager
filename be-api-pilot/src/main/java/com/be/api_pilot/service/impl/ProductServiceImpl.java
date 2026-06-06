package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.request.SearchProductRequest;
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

@Service
public class ProductServiceImpl implements IProductService {
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private ProductMapper productMapper;

	@Override
	public Page<ProductResponse> search(SearchProductRequest request, Pageable pageable) {
		Page<ProductEntity> products = productRepository.search(
				request.getProductName(),
				request.getBrandId(),
				request.getMinPrice(),
				request.getMaxPrice(),
				pageable);
		return products.map(productMapper::toResponse);
	}

	@Override
	public Page<ProductResponse> getAll(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(Sort.Direction.DESC, "productId"));
		Page<ProductEntity> products = productRepository.findAll(sortedPageable);
		return products.map(productMapper::toResponse);
	}

	@Override
	public Page<ProductResponse> getAllIsActive(Pageable pageable) {
		Page<ProductEntity> products = productRepository.findByIsActiveTrue(pageable);
		return products.map(productMapper::toResponse);
	}
	
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse getById(Integer id) {
		ProductEntity productEntity = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
		return productMapper.toResponse(productEntity);
	}

	@Override
	public Boolean getByBrandId(Integer id) {
		return productRepository.findAllByBrand_BrandId(id).size() > 0;
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse create(CreateProductRequest request) {
		BrandEntity brandId = brandRepository.findById(request.getBrandId()).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		if (productRepository.existsByProductName(request.getProductName()))
			throw new AppException(ErrorCode.PRODUCT_NAME_EXIST);
		ProductEntity productEntity = productMapper.toEntity(request);
		productEntity.setBrand(brandId);
		return productMapper.toResponse(productRepository.save(productEntity));
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public ProductResponse update(Integer productId, UpdateProductRequest request) {
		ProductEntity productEntity = productRepository.findById(productId).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
		BrandEntity brandId = brandRepository.findById(request.getBrandId()).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));

		if (productRepository.existsByProductNameAndProductIdNot(request.getProductName(),productId))
			throw new AppException(ErrorCode.PRODUCT_NAME_EXIST);

		if(!brandId.getStatus() && request.getIsActive())
			throw new AppException(ErrorCode.STATUS_BRAND_OFF);

		if (request.getQuantity() == 0){
			if(request.getIsActive())
				throw new AppException(ErrorCode.QUANTITY_NOT_NULL);
			request.setIsActive(false);
		}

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
