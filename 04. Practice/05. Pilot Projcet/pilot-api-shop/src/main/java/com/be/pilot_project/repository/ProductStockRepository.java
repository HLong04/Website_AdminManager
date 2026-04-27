package com.be.pilot_project.repository;

import com.be.pilot_project.entity.ProductStock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductStockRepository extends JpaRepository<ProductStock, ProductStock.ProductStockId> {
	
	// 1. Dùng lúc cần lấy nhanh không phân trang
	List<ProductStock> findByProduct_ProductID(Integer productID);
	
	List<ProductStock> findByBranch_BranchID(Integer branchID);
	
	// =========================================================================
	// 2. NGHIỆP VỤ TÌM KIẾM THEO KHO VÀ TÊN SẢN PHẨM (Dành cho Admin/Quản lý kho)
	// =========================================================================
	@Query("SELECT ps FROM ProductStock ps " +
			"JOIN ps.product p " + // Nối sang bảng Product để lấy Tên
			"WHERE (:branchId IS NULL OR ps.branch.branchID = :branchId) " +
			"AND (:keyword IS NULL OR LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%')))")
	Page<ProductStock> searchStockByBranchAndProductName(
			@Param("branchId") Integer branchId,
			@Param("keyword") String keyword,
			Pageable pageable
	);
	
	// =========================================================================
	// (Tuỳ chọn thêm) 3. TÌM NHỮNG SẢN PHẨM SẮP HẾT HÀNG TRONG 1 KHO
	// =========================================================================
	@Query("SELECT ps FROM ProductStock ps " +
			"WHERE ps.branch.branchID = :branchId AND ps.stockQuantity <= :minQuantity")
	Page<ProductStock> findLowStockProducts(@Param("branchId") Integer branchId, @Param("minQuantity") Integer minQuantity, Pageable pageable);
}
