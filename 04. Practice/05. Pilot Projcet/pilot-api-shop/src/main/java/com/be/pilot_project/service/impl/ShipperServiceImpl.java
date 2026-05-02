package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.ShipperDTO;
import com.be.pilot_project.entity.Shipper;
import com.be.pilot_project.mapper.ShipperMapper;
import com.be.pilot_project.repository.ShipperRepository;
import com.be.pilot_project.service.interfaces.IShipperService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ShipperServiceImpl implements IShipperService {
	
	private final ShipperRepository shipperRepository;
	private final ShipperMapper shipperMapper;
	
	@Override
	@Transactional(readOnly = true)
	public Page<ShipperDTO> getAll(Pageable pageable) {
		return shipperRepository.findAll(pageable)
				.map(shipperMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<ShipperDTO> searchByName(String keyword, Pageable pageable) {
		return shipperRepository.searchByShipperNamePage(keyword, pageable)
				.map(shipperMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public ShipperDTO getById(Integer id) {
		return shipperMapper.toDto(findOrThrow(id));
	}
	
	@Override
	public ShipperDTO create(ShipperDTO dto) {
		return shipperMapper.toDto(
				shipperRepository.save(shipperMapper.toEntity(dto))
		);
	}
	
	@Override
	public ShipperDTO update(Integer id, ShipperDTO dto) {
		Shipper shipper = findOrThrow(id);
		shipperMapper.updateEntity(dto, shipper);
		return shipperMapper.toDto(shipperRepository.save(shipper));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		shipperRepository.deleteById(id);
	}
	
	private Shipper findOrThrow(Integer id) {
		return shipperRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Shipper không tồn tại với id: " + id));
	}
}