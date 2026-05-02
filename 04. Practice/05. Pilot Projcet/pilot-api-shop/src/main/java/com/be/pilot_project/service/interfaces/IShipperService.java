package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.ShipperDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IShipperService {
	Page<ShipperDTO> getAll(Pageable pageable);
	
	Page<ShipperDTO> searchByName(String keyword, Pageable pageable);
	
	ShipperDTO getById(Integer id);
	
	ShipperDTO create(ShipperDTO dto);
	
	ShipperDTO update(Integer id, ShipperDTO dto);
	
	void delete(Integer id);
}
