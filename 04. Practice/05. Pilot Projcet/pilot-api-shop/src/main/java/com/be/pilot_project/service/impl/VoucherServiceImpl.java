package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.VoucherDTO;
import com.be.pilot_project.entity.Voucher;
import com.be.pilot_project.mapper.VoucherMapper;
import com.be.pilot_project.repository.VoucherRepository;
import com.be.pilot_project.service.interfaces.IVoucherService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class VoucherServiceImpl implements IVoucherService {
	
	private final VoucherRepository voucherRepository;
	private final VoucherMapper voucherMapper;
	
	@Override
	@Transactional(readOnly = true)
	public Page<VoucherDTO> getAll(Pageable pageable) {
		return voucherRepository.findAll(pageable).map(voucherMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<VoucherDTO> getActive(Pageable pageable) {
		return voucherRepository.findByIsActiveTrue(pageable).map(voucherMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<VoucherDTO> searchByCode(String keyword, Pageable pageable) {
		return voucherRepository.searchByVoucherCodePage(keyword, pageable).map(voucherMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public VoucherDTO getById(Integer id) {
		return voucherMapper.toDto(findOrThrow(id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public VoucherDTO getByCode(String code) {
		return voucherMapper.toDto(
				voucherRepository
						.findByVoucherCode(code)
						.orElseThrow(() -> new EntityNotFoundException("Voucher không tồn tại: " + code)));
	}
	
	@Override
	public VoucherDTO create(VoucherDTO dto) {
		// Không cho trùng mã
		if (voucherRepository.findByVoucherCode(dto.getVoucherCode()).isPresent()) {
			throw new IllegalArgumentException("Mã voucher đã tồn tại: " + dto.getVoucherCode());
		}
		
		validateVoucher(dto);
		
		Voucher voucher = voucherMapper.toEntity(dto);
		voucher.setUsedCount(0);
		voucher.setIsActive(true);
		
		return voucherMapper.toDto(voucherRepository.save(voucher));
	}
	
	@Override
	public VoucherDTO update(Integer id, VoucherDTO dto) {
		Voucher voucher = findOrThrow(id);
		
		// Kiểm tra trùng code với voucher khác
		voucherRepository
				.findByVoucherCode(dto.getVoucherCode())
				.ifPresent(
						existing -> {
							if (!existing.getVoucherID().equals(id)) {
								throw new IllegalArgumentException(
										"Mã voucher đã tồn tại: " + dto.getVoucherCode());
							}
						});
		
		validateVoucher(dto);
		voucherMapper.updateEntity(dto, voucher);
		return voucherMapper.toDto(voucherRepository.save(voucher));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		voucherRepository.deleteById(id);
	}
	
	@Override
	public void activate(Integer id) {
		Voucher voucher = findOrThrow(id);
		voucher.setIsActive(true);
		voucherRepository.save(voucher);
	}
	
	@Override
	public void deactivate(Integer id) {
		Voucher voucher = findOrThrow(id);
		voucher.setIsActive(false);
		voucherRepository.save(voucher);
	}
	
	@Override
	public VoucherDTO apply(String code) {
		Voucher voucher =
				voucherRepository
						.findByVoucherCode(code)
						.orElseThrow(() -> new EntityNotFoundException("Mã voucher không tồn tại: " + code));
		
		// Kiểm tra còn hiệu lực không
		if (!voucher.getIsActive()) {
			throw new IllegalStateException("Voucher đã bị vô hiệu hóa");
		}
		
		LocalDateTime now = LocalDateTime.now();
		if (now.isBefore(voucher.getStartDate())) {
			throw new IllegalStateException("Voucher chưa đến thời gian sử dụng");
		}
		if (now.isAfter(voucher.getEndDate())) {
			throw new IllegalStateException("Voucher đã hết hạn");
		}
		
		// Kiểm tra còn lượt dùng không
		if (voucher.getUsedCount() >= voucher.getUsageLimit()) {
			throw new IllegalStateException("Voucher đã hết lượt sử dụng");
		}
		
		// Tăng usedCount
		voucher.setUsedCount(voucher.getUsedCount() + 1);
		return voucherMapper.toDto(voucherRepository.save(voucher));
	}
	
	// --- Helper ---
	
	private void validateVoucher(VoucherDTO dto) {
		// Phải có ít nhất 1 trong 2: discountPercent hoặc discountAmount
		boolean hasPercent =
				dto.getDiscountPercent() != null && dto.getDiscountPercent().compareTo(BigDecimal.ZERO) > 0;
		boolean hasAmount =
				dto.getDiscountAmount() != null && dto.getDiscountAmount().compareTo(BigDecimal.ZERO) > 0;
		
		if (!hasPercent && !hasAmount) {
			throw new IllegalArgumentException(
					"Voucher phải có ít nhất một trong hai: phần trăm giảm hoặc số tiền giảm");
		}
		
		// Ngày kết thúc phải sau ngày bắt đầu
		if (dto.getEndDate().isBefore(dto.getStartDate())) {
			throw new IllegalArgumentException("Ngày kết thúc phải sau ngày bắt đầu");
		}
	}
	
	private Voucher findOrThrow(Integer id) {
		return voucherRepository
				.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Voucher không tồn tại với id: " + id));
	}
}
