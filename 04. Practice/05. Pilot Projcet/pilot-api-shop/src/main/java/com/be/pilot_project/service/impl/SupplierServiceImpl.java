package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.SupplierDTO;
import com.be.pilot_project.entity.Supplier;
import com.be.pilot_project.mapper.SupplierMapper;
import com.be.pilot_project.repository.SupplierRepository;
import com.be.pilot_project.service.interfaces.ISupplierService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class SupplierServiceImpl implements ISupplierService {
	
	private final SupplierRepository supplierRepository;
	private final SupplierMapper supplierMapper;
	
	@Override
	@Transactional(readOnly = true)
	public Page<SupplierDTO> getAll(Pageable pageable) {
		return supplierRepository.findAll(pageable)
				.map(supplierMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<SupplierDTO> searchByName(String keyword, Pageable pageable) {
		return supplierRepository.searchBySupplierNamePage(keyword, pageable)
				.map(supplierMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public SupplierDTO getById(Integer id) {
		return supplierMapper.toDto(findOrThrow(id));
	}
	
	@Override
	public SupplierDTO create(SupplierDTO dto) {
		if (supplierRepository.checkEmailExist(dto.getEmail(), 0)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		return supplierMapper.toDto(
				supplierRepository.save(supplierMapper.toEntity(dto))
		);
	}
	
	@Override
	public SupplierDTO update(Integer id, SupplierDTO dto) {
		Supplier supplier = findOrThrow(id);
		
		if (supplierRepository.checkEmailExist(dto.getEmail(), id)) {
			throw new IllegalArgumentException("Email đã tồn tại: " + dto.getEmail());
		}
		
		supplierMapper.updateEntity(dto, supplier);
		return supplierMapper.toDto(supplierRepository.save(supplier));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		supplierRepository.deleteById(id);
	}
	
	private Supplier findOrThrow(Integer id) {
		return supplierRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Nhà cung cấp không tồn tại với id: " + id));
	}
}