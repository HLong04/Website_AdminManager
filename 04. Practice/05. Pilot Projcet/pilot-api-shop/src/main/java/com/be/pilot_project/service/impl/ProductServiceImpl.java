package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.ProductAttributeDTO;
import com.be.pilot_project.dto.ProductDTO;
import com.be.pilot_project.dto.ProductPhotoDTO;
import com.be.pilot_project.entity.*;
import com.be.pilot_project.mapper.ProductAttributeMapper;
import com.be.pilot_project.mapper.ProductMapper;
import com.be.pilot_project.mapper.ProductPhotoMapper;
import com.be.pilot_project.repository.*;
import com.be.pilot_project.service.interfaces.IProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
	
	private final ProductRepository productRepository;
	private final ProductPhotoRepository productPhotoRepository;
	private final ProductAttributeRepository productAttributeRepository;
	private final CategoryRepository categoryRepository;
	private final SupplierRepository supplierRepository;
	private final ProductMapper productMapper;
	private final ProductPhotoMapper productPhotoMapper;
	private final ProductAttributeMapper productAttributeMapper;
	
	// ĐỌC
	
	@Override
	@Transactional(readOnly = true)
	public Page<ProductDTO> getAll(Pageable pageable) {
		return productRepository.findAll(pageable)
				.map(productMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<ProductDTO> search(String keyword, Integer categoryId, Integer supplierId,
								   BigDecimal minPrice, BigDecimal maxPrice,
								   Boolean isSelling, Pageable pageable) {
		return productRepository.searchProductsWithFilters(
						keyword, categoryId, supplierId, minPrice, maxPrice, isSelling, pageable)
				.map(productMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public ProductDTO getById(Integer id) {
		return productMapper.toDto(findOrThrow(id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public ProductDTO getDetail(Integer id) {
		Product product = productRepository.findByIdWithDetails(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Sản phẩm không tồn tại với id: " + id));
		return productMapper.toDto(product);
	}
	
	// CRUD SẢN PHẨM
	
	@Override
	public ProductDTO create(ProductDTO dto) {
		Product product = productMapper.toEntity(dto);
		
		// Gán category và supplier đầy đủ thay vì chỉ có ID
		product.setCategory(findCategoryOrThrow(dto.getCategoryId()));
		product.setSupplier(findSupplierOrThrow(dto.getSupplierId()));
		product.setIsSelling(true);
		
		return productMapper.toDto(productRepository.save(product));
	}
	
	@Override
	public ProductDTO update(Integer id, ProductDTO dto) {
		Product product = findOrThrow(id);
		
		// Cập nhật các field cơ bản
		product.setProductName(dto.getProductName());
		product.setProductDescription(dto.getProductDescription());
		product.setUnit(dto.getUnit());
		product.setPrice(dto.getPrice());
		product.setPhoto(dto.getPhoto());
		
		// Cập nhật category nếu thay đổi
		if (dto.getCategoryId() != null) {
			product.setCategory(findCategoryOrThrow(dto.getCategoryId()));
		}
		
		// Cập nhật supplier nếu thay đổi
		if (dto.getSupplierId() != null) {
			product.setSupplier(findSupplierOrThrow(dto.getSupplierId()));
		}
		
		return productMapper.toDto(productRepository.save(product));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		productRepository.deleteById(id);
	}
	
	@Override
	public void toggleSelling(Integer id) {
		Product product = findOrThrow(id);
		product.setIsSelling(!product.getIsSelling());
		productRepository.save(product);
	}
	
	// PHOTOS
	
	@Override
	public ProductPhotoDTO addPhoto(Integer productId, ProductPhotoDTO dto) {
		Product product = findOrThrow(productId);
		
		ProductPhoto photo = productPhotoMapper.toEntity(dto);
		photo.setProduct(product);
		photo.setIsHidden(false);
		
		return productPhotoMapper.toDto(productPhotoRepository.save(photo));
	}
	
	@Override
	public void deletePhoto(Long photoId) {
		if (!productPhotoRepository.existsById(photoId)) {
			throw new EntityNotFoundException("Ảnh không tồn tại với id: " + photoId);
		}
		productPhotoRepository.deleteById(photoId);
	}
	
	@Override
	public void togglePhotoVisibility(Long photoId) {
		ProductPhoto photo = productPhotoRepository.findById(photoId)
				.orElseThrow(() -> new EntityNotFoundException(
						"Ảnh không tồn tại với id: " + photoId));
		photo.setIsHidden(!photo.getIsHidden());
		productPhotoRepository.save(photo);
	}
	
	// ATTRIBUTES
	
	@Override
	public ProductAttributeDTO addAttribute(Integer productId, ProductAttributeDTO dto) {
		Product product = findOrThrow(productId);
		
		ProductAttribute attribute = productAttributeMapper.toEntity(dto);
		attribute.setProduct(product);
		
		return productAttributeMapper.toDto(productAttributeRepository.save(attribute));
	}
	
	@Override
	public ProductAttributeDTO updateAttribute(Long attributeId, ProductAttributeDTO dto) {
		ProductAttribute attribute = productAttributeRepository.findById(attributeId)
				.orElseThrow(() -> new EntityNotFoundException(
						"Attribute không tồn tại với id: " + attributeId));
		
		attribute.setAttributeName(dto.getAttributeName());
		attribute.setAttributeValue(dto.getAttributeValue());
		attribute.setDisplayOrder(dto.getDisplayOrder());
		
		return productAttributeMapper.toDto(productAttributeRepository.save(attribute));
	}
	
	@Override
	public void deleteAttribute(Long attributeId) {
		if (!productAttributeRepository.existsById(attributeId)) {
			throw new EntityNotFoundException("Attribute không tồn tại với id: " + attributeId);
		}
		productAttributeRepository.deleteById(attributeId);
	}
	
	// =========================================================================
	// HELPER
	// =========================================================================
	
	private Product findOrThrow(Integer id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Sản phẩm không tồn tại với id: " + id));
	}
	
	private Category findCategoryOrThrow(Integer categoryId) {
		return categoryRepository.findById(categoryId)
				.orElseThrow(() -> new EntityNotFoundException(
						"Danh mục không tồn tại với id: " + categoryId));
	}
	
	private Supplier findSupplierOrThrow(Integer supplierId) {
		return supplierRepository.findById(supplierId)
				.orElseThrow(() -> new EntityNotFoundException(
						"Nhà cung cấp không tồn tại với id: " + supplierId));
	}
}
