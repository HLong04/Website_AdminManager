package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Voucher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoucherRepository extends JpaRepository<Voucher, Integer> {
	
	// 1. Tìm mã Voucher
	Optional<Voucher> findByVoucherCode(String voucherCode);
	
	// 2. Tìm kiếm Voucher theo mã có phân trang cho admin
	@Query("SELECT v FROM Voucher v WHERE v.voucherCode LIKE %:keyword%")
	Page<Voucher> searchByVoucherCodePage(@Param("keyword") String keyword, Pageable pageable);
	
	// 3. Lấy danh sách các Voucher đang được kích hoạt (isActive = true)
	Page<Voucher> findByIsActiveTrue(Pageable pageable);
}
