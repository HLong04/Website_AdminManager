package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Shipper;
import org.springframework.data.domain.Page;

public interface IShipperService {
	// Tìm kiếm và phân trang
	Page<Shipper> searchShippers(String keyword, int page, int size);
	
	// Lấy chi tiết 1 Shipper
	Shipper getShipperById(Integer id);
	
	// Thêm mới
	Shipper createShipper(Shipper shipper);
	
	// Cập nhật
	Shipper updateShipper(Integer id, Shipper shipper);
	
	// Xóa (Trả về true nếu thành công, false nếu dính khóa ngoại)
	boolean deleteShipper(Integer id);
}
