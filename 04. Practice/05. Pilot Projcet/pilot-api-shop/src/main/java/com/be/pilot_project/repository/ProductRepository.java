package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
	
	// Các hàm tự sinh cơ bản (đã chuẩn, giữ nguyên)
	Page<Product> findByCategory_CategoryID(Integer categoryId, Pageable pageable);
	Page<Product> findBySupplier_SupplierID(Integer supplierId, Pageable pageable);
	Page<Product> findByIsSelling(Boolean isSelling, Pageable pageable);
	
	// =========================================================================
	// TRÙM CUỐI TÌM KIẾM SẢN PHẨM (Đã thêm Khoảng giá và Nhà cung cấp)
	// =========================================================================
	@Query("SELECT p FROM Product p " +
			"WHERE (:keyword IS NULL OR LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
			"AND (:categoryId IS NULL OR p.category.categoryID = :categoryId) " +
			"AND (:supplierId IS NULL OR p.supplier.supplierID = :supplierId) " +
			"AND (:minPrice IS NULL OR p.price >= :minPrice) " +
			"AND (:maxPrice IS NULL OR p.price <= :maxPrice) " +
			"AND (:isSelling IS NULL OR p.isSelling = :isSelling)")
	Page<Product> searchProductsWithFilters(
			@Param("keyword") String keyword,
			@Param("categoryId") Integer categoryId,
			@Param("supplierId") Integer supplierId,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice,
			@Param("isSelling") Boolean isSelling,
			Pageable pageable
	);
	
	// =========================================================================
	// LẤY CHI TIẾT SẢN PHẨM (Kèm Ảnh và Thuộc tính) - Chống lỗi N+1
	// (Nhớ đổi List thành Set trong Entity như đã nhắc ở trên)
	// =========================================================================
	@Query("SELECT DISTINCT p FROM Product p " +
			"LEFT JOIN FETCH p.photos " +
			"LEFT JOIN FETCH p.attributes " +
			"WHERE p.productID = :id")
	Optional<Product> findByIdWithDetails(@Param("id") Integer id);
}
