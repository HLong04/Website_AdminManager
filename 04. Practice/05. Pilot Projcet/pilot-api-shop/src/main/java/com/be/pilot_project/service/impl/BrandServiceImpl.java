package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.BrandDTO;
import com.be.pilot_project.entity.Brand;
import com.be.pilot_project.mapper.BrandMapper;
import com.be.pilot_project.repository.BrandRepository;
import com.be.pilot_project.service.interfaces.IBrandService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
@RequiredArgsConstructor
public class BrandServiceImpl implements IBrandService {
	
	private final BrandRepository brandRepository;
	private final BrandMapper brandMapper;
	
	@Override
	@Transactional(readOnly = true)
	public Page<BrandDTO> getAll(Pageable pageable) {
		return brandRepository.findAll(pageable)
				.map(brandMapper::toDto);
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public BrandDTO getById(Integer id) {
		return brandMapper.toDto(findOrThrow(id));
	}
	
	@Override
	public BrandDTO create(BrandDTO dto) {
		Brand brand = brandMapper.toEntity(dto);
		brand.setIsActive(true);
		return brandMapper.toDto(brandRepository.save(brand));
	}
	
	@Override
	public BrandDTO update(Integer id, BrandDTO dto) {
		Brand brand = findOrThrow(id);
		brandMapper.updateEntity(dto, brand);
		return brandMapper.toDto(brandRepository.save(brand));
	}
	
	@Override
	public void activate(Integer id) {
		Brand brand = findOrThrow(id);
		brand.setIsActive(true);
		brandRepository.save(brand);
	}
	
	@Override
	public void deactivate(Integer id) {
		Brand brand = findOrThrow(id);
		brand.setIsActive(false);
		brandRepository.save(brand);
	}
	
	private Brand findOrThrow(Integer id) {
		return brandRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Thương hiệu không tồn tại với id: " + id));
	}
}