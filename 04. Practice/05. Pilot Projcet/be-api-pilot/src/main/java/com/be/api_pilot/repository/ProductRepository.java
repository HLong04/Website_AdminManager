package com.be.api_pilot.repository;

import com.be.api_pilot.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
	boolean existsByBrand_BrandID(Integer brandId);
	
	@Query("SELECT p FROM ProductEntity p WHERE " +
		   "(:productName IS NULL OR p.productName LIKE %:productName%) AND " +
		   "(:brandId IS NULL OR p.brand.brandID = :brandId) AND " +
		   "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
		   "(:maxPrice IS NULL OR p.price <= :maxPrice)")
	Page<ProductEntity> search(
			@Param("productName") String productName,
			@Param("brandId") Integer brandId,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice,
			Pageable pageable);
}
