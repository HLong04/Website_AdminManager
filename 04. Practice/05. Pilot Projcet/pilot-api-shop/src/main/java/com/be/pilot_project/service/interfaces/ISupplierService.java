package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Supplier;
import org.springframework.data.domain.Page;

public interface ISupplierService {
	Page<Supplier> searchSuppliers(String keyword, int page, int size);
	Supplier getSupplierById(Integer id);
	Supplier createSupplier(Supplier supplier);
	Supplier updateSupplier(Integer id, Supplier supplier);
	boolean deleteSupplier(Integer id);
}