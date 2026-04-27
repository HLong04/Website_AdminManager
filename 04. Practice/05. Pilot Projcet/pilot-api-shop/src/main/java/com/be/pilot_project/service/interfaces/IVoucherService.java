package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Voucher;
import org.springframework.data.domain.Page;

public interface IVoucherService {
	Page<Voucher> searchVouchers(String keyword, int page, int size);
	Page<Voucher> getActiveVouchers(int page, int size);
	Voucher getVoucherById(Integer id);
	Voucher createVoucher(Voucher voucher);
	Voucher updateVoucher(Integer id, Voucher voucher);
	void toggleActiveStatus(Integer id);
	
	Voucher validateAndGetVoucher(String voucherCode);
}