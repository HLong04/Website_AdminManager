package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.EmployeeDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IEmployeeService {
	Page<EmployeeDTO> getAll(Pageable pageable);
	
	Page<EmployeeDTO> searchByName(String keyword, Pageable pageable);
	
	EmployeeDTO getById(Integer id);
	
	EmployeeDTO create(EmployeeDTO dto);
	
	EmployeeDTO update(Integer id, EmployeeDTO dto);
	
	List<EmployeeDTO> getByWorkingStatus(boolean isWorking);
	
	void lockAccount(Integer id);
	
	void unlockAccount(Integer id);
	
	void changeRole(Integer id, String role);
}
