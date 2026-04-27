package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Voucher;
import com.be.pilot_project.repository.VoucherRepository;
import com.be.pilot_project.service.interfaces.IVoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VoucherServiceImpl implements IVoucherService {
	
	@Autowired
	private VoucherRepository voucherRepository;
	
	@Override
	public Page<Voucher> searchVouchers(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		String safeKeyword = (keyword == null) ? "" : keyword;
		return voucherRepository.searchByVoucherCodePage(safeKeyword, pageable);
	}
	
	@Override
	public Page<Voucher> getActiveVouchers(int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return voucherRepository.findByIsActiveTrue(pageable);
	}
	
	@Override
	public Voucher getVoucherById(Integer id) {
		return voucherRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy Voucher!"));
	}
	
	@Override
	public Voucher createVoucher(Voucher voucher) {
		// 1. Kiểm tra mã trùng
		if (voucherRepository.findByVoucherCode(voucher.getVoucherCode()).isPresent()) {
			throw new RuntimeException("Mã Voucher này đã tồn tại!");
		}
		
		if (voucher.getEndDate().isBefore(voucher.getStartDate())) {
			throw new RuntimeException("Ngày kết thúc phải diễn ra SAU ngày bắt đầu!");
		}
		
		voucher.setVoucherID(null);
		voucher.setUsedCount(0); // Đảm bảo tạo mới thì số lượt dùng luôn bằng 0
		return voucherRepository.save(voucher);
	}
	
	@Override
	public Voucher updateVoucher(Integer id, Voucher voucher) {
		Voucher existingVoucher = getVoucherById(id);
		
		// Kiểm tra mã trùng nhưng bỏ qua chính nó
		Optional<Voucher> checkCode = voucherRepository.findByVoucherCode(voucher.getVoucherCode());
		if (checkCode.isPresent() && !checkCode.get().getVoucherID().equals(id)) {
			throw new RuntimeException("Mã Voucher này đã bị trùng với một mã khác!");
		}
		
		if (voucher.getEndDate().isBefore(voucher.getStartDate())) {
			throw new RuntimeException("Ngày kết thúc phải diễn ra SAU ngày bắt đầu!");
		}
		
		existingVoucher.setVoucherCode(voucher.getVoucherCode());
		existingVoucher.setDiscountPercent(voucher.getDiscountPercent());
		existingVoucher.setDiscountAmount(voucher.getDiscountAmount());
		existingVoucher.setStartDate(voucher.getStartDate());
		existingVoucher.setEndDate(voucher.getEndDate());
		existingVoucher.setUsageLimit(voucher.getUsageLimit());
		
		return voucherRepository.save(existingVoucher);
	}
	
	@Override
	public void toggleActiveStatus(Integer id) {
		Voucher voucher = getVoucherById(id);
		voucher.setIsActive(!voucher.getIsActive());
		voucherRepository.save(voucher);
	}
	

	@Override
	public Voucher validateAndGetVoucher(String voucherCode) {
		Voucher voucher = voucherRepository.findByVoucherCode(voucherCode)
				.orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại!"));
		
		if (!voucher.getIsActive()) {
			throw new RuntimeException("Mã giảm giá này đã bị vô hiệu hóa!");
		}
		
		LocalDateTime now = LocalDateTime.now();
		if (now.isBefore(voucher.getStartDate())) {
			throw new RuntimeException("Mã giảm giá này chưa đến thời gian sử dụng!");
		}
		
		if (now.isAfter(voucher.getEndDate())) {
			throw new RuntimeException("Mã giảm giá này đã hết hạn!");
		}
		
		if (voucher.getUsageLimit() != null && voucher.getUsedCount() >= voucher.getUsageLimit()) {
			throw new RuntimeException("Mã giảm giá này đã hết lượt sử dụng!");
		}
		
		return voucher;
	}
}