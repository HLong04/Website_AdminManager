package com.be.api_pilot.service.impl;

import com.be.api_pilot.dto.request.CreateBrandRequest;
import com.be.api_pilot.dto.request.UpdateBrandRequest;
import com.be.api_pilot.dto.response.BrandResponse;
import com.be.api_pilot.entity.BrandEntity;
import com.be.api_pilot.entity.ProductEntity;
import com.be.api_pilot.exception.AppException;
import com.be.api_pilot.exception.ErrorCode;
import com.be.api_pilot.mapper.BrandMapper;
import com.be.api_pilot.repository.BrandRepository;
import com.be.api_pilot.repository.ProductRepository;
import com.be.api_pilot.service.IBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BrandServiceImpl implements IBrandService {
	@Autowired
	private BrandRepository brandRepository;
	@Autowired
	private BrandMapper brandMapper;
	@Autowired
	private ProductRepository productRepository;

	@Override
	public Page<BrandResponse> search(String brandName, Pageable pageable) {
		Page<BrandEntity> brands = brandRepository.findByBrandNameContainingIgnoreCase(brandName,pageable);
		return brands.map(brandMapper::toResponse);
	}
<<<<<<< HEAD
	
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

	@Override
	public Page<BrandResponse> getAll(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(Sort.Direction.ASC, "brandName"));
		Page<BrandEntity> brands = brandRepository.findAll(sortedPageable);
		return brands.map(brandMapper::toResponse);
	}

	@Override
<<<<<<< HEAD
	public Page<BrandResponse> getAllByStatus(Pageable pageable) {
		Page<BrandEntity> brands = brandRepository.findByStatusTrue(pageable);
		return brands.map(brandMapper::toResponse);
	}

	@Override
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
	public Page<BrandResponse> getAllBrandSortId(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(Sort.Direction.DESC, "brandId"));
		Page<BrandEntity> brands = brandRepository.findAll(sortedPageable);
		return brands.map(brandMapper::toResponse);
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public BrandResponse getById(Integer brandId) {
		BrandEntity brandEntity = brandRepository.findById(brandId).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		return brandMapper.toResponse(brandEntity);
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public BrandResponse create(CreateBrandRequest request) {
		BrandEntity brandEntity = brandMapper.toEntity(request);
		if (brandRepository.existsByBrandName(request.getBrandName()))
			throw new AppException(ErrorCode.BRAND_NAME_EXIST);
		return brandMapper.toResponse(brandRepository.save(brandEntity));
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public BrandResponse update(Integer brandId, UpdateBrandRequest request) {
		BrandEntity brandEntity = brandRepository.findById(brandId).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		if (brandRepository.existsByBrandNameAndBrandIdNot(request.getBrandName(),brandId))
			throw new AppException(ErrorCode.BRAND_NAME_EXIST);
		if (!brandEntity.getStatus().equals(request.getStatus()))
			productRepository.updateIsActiveByBrandId(brandId, request.getStatus());
		brandEntity.setBrandName(request.getBrandName());
		brandEntity.setDescription(request.getDescription());
		brandEntity.setLogo(request.getLogo());
		brandEntity.setStatus(request.getStatus());
		return brandMapper.toResponse(brandRepository.save(brandEntity));
	}

	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public Boolean delete(Integer brandId) {
		BrandEntity brandEntity = brandRepository.findById(brandId).orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
		List<ProductEntity> list = productRepository.findAllByBrand_BrandId(brandId);
		productRepository.deleteAll(list);
		brandRepository.delete(brandEntity);
		return true;
	}
}
