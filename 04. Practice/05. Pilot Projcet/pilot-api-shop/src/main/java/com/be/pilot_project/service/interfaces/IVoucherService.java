package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.VoucherDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IVoucherService {
	Page<VoucherDTO> getAll(Pageable pageable);
	
	Page<VoucherDTO> getActive(Pageable pageable);
	
	Page<VoucherDTO> searchByCode(String keyword, Pageable pageable);
	
	VoucherDTO getById(Integer id);
	
	VoucherDTO getByCode(String code);
	
	VoucherDTO create(VoucherDTO dto);
	
	VoucherDTO update(Integer id, VoucherDTO dto);
	
	void delete(Integer id);
	
	void activate(Integer id);
	
	void deactivate(Integer id);
	
	VoucherDTO apply(String code); // dùng khi khách áp mã ở checkout
}