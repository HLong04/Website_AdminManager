package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Supplier;
import com.be.pilot_project.repository.SupplierRepository;
import com.be.pilot_project.service.interfaces.ISupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SupplierServiceImpl implements ISupplierService {
	
	@Autowired
	private SupplierRepository supplierRepository;
	
	@Override
	public Page<Supplier> searchSuppliers(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		String safeKeyword = (keyword == null) ? "" : keyword;
		return supplierRepository.searchBySupplierNamePage(safeKeyword, pageable);
	}
	
	@Override
	public Supplier getSupplierById(Integer id) {
		return supplierRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy Nhà cung cấp với ID: " + id));
	}
	
	@Override
	public Supplier createSupplier(Supplier supplier) {
		supplier.setSupplierID(null);
		return supplierRepository.save(supplier);
	}
	
	@Override
	public Supplier updateSupplier(Integer id, Supplier supplier) {
		Supplier existingSupplier = getSupplierById(id);
		
		existingSupplier.setSupplierName(supplier.getSupplierName());
		existingSupplier.setContactName(supplier.getContactName());
		existingSupplier.setAddress(supplier.getAddress());
		existingSupplier.setPhone(supplier.getPhone());
		existingSupplier.setEmail(supplier.getEmail());
		return supplierRepository.save(existingSupplier);
	}
	
	@Override
	public boolean deleteSupplier(Integer id) {
		try {
			Supplier existingSupplier = getSupplierById(id);
			supplierRepository.delete(existingSupplier);
			return true;
		} catch (DataIntegrityViolationException e) {
			return false;
		}
	}
}