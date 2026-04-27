package com.be.pilot_project.controller;

import com.be.pilot_project.dto.ShipperDTO;
import com.be.pilot_project.entity.Shipper;
import com.be.pilot_project.mapper.ShipperMapper;
import com.be.pilot_project.service.interfaces.IShipperService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/shippers")
@CrossOrigin("*") // Cho phép React gọi API mà không bị lỗi CORS
public class ShipperController {
	@Autowired
	IShipperService shipperService;
	@Autowired
	ShipperMapper shipperMapper;
	
	@GetMapping()
	public ResponseEntity<Page<ShipperDTO>> getAllShippers(@RequestParam(defaultValue = "") String keyword, @RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page, @RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Page<Shipper> shipperPage = shipperService.searchShippers(keyword, page, size);
		Page<ShipperDTO> dtoPage = shipperPage.map(shipperMapper::toDto);
		return ResponseEntity.ok(dtoPage);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ShipperDTO> getShipperById(@PathVariable Integer id) {
		Shipper shipper = shipperService.getShipperById(id);
		return ResponseEntity.ok(shipperMapper.toDto(shipper));
	}
	
	@PostMapping
	public ResponseEntity<ShipperDTO> createShipper(@Valid @RequestBody ShipperDTO dto) {
		Shipper entity = shipperMapper.toEntity(dto);
		Shipper savedShipper = shipperService.createShipper(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(shipperMapper.toDto(savedShipper));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ShipperDTO> updateShipper(
			@PathVariable Integer id,
			@Valid @RequestBody ShipperDTO dto) {
		Shipper entity = shipperMapper.toEntity(dto);
		Shipper updatedShipper = shipperService.updateShipper(id, entity);
		return ResponseEntity.ok(shipperMapper.toDto(updatedShipper));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteShipper(@PathVariable Integer id) {
		boolean isDeleted = shipperService.deleteShipper(id);
		if (isDeleted) {
			return ResponseEntity.ok("Xóa Shipper thành công!");
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("Không thể xóa: Shipper này đang có đơn hàng liên quan!");
		}
	}
}
