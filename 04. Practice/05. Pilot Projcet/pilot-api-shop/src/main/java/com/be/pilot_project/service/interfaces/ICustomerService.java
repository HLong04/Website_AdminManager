package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.utils.FormChangePassword;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICustomerService {
	Page<CustomerDTO> getAll(Pageable pageable);
	
	Page<CustomerDTO> searchByName(String keyword, Pageable pageable);
	
	CustomerDTO getById(Integer id);
	
	CustomerDTO create(CustomerDTO dto);
	
	CustomerDTO update(Integer id, CustomerDTO dto);
	
	void delete(Integer id);
	
	List<CustomerDTO> getByLockedStatus(boolean isLocked);
	
	void lockAccount(Integer id);
	
	void unlockAccount(Integer id);
	
	void changePassword(Integer id, FormChangePassword form);
}