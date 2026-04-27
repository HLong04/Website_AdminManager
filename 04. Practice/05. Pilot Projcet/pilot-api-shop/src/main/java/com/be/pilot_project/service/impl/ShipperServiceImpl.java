package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Shipper;
import com.be.pilot_project.repository.ShipperRepository;
import com.be.pilot_project.service.interfaces.IShipperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ShipperServiceImpl implements IShipperService {
	
	@Autowired
	private ShipperRepository shipperRepository;
	
	@Override
	public Page<Shipper> searchShippers(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		// Nếu không có từ khóa thì gán rỗng để tìm tất cả
		String safeKeyword = (keyword == null) ? "" : keyword;
		return shipperRepository.searchByShipperNamePage(safeKeyword, pageable);
	}
	
	@Override
	public Shipper getShipperById(Integer id) {
		return shipperRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy Shipper với ID: " + id));
	}
	
	@Override
	public Shipper createShipper(Shipper shipper) {
		shipper.setShipperID(null);
		return shipperRepository.save(shipper);
	}
	
	@Override
	public Shipper updateShipper(Integer id, Shipper shipper) {
		Shipper existingShipper = getShipperById(id);
		
		existingShipper.setShipperName(shipper.getShipperName());
		existingShipper.setPhone(shipper.getPhone());
		return shipperRepository.save(existingShipper);
	}
	
	@Override
	public boolean deleteShipper(Integer id) {
		try {
			Shipper existingShipper = getShipperById(id);
			shipperRepository.delete(existingShipper);
			return true;
		} catch (DataIntegrityViolationException e) {
			return false;
		}
	}
}
