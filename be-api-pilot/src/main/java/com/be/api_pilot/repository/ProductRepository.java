package com.be.api_pilot.repository;

import com.be.api_pilot.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
	Boolean existsByProductName(String productName);
	Boolean existsByProductNameAndProductIdNot(String productName, Integer productId);
<<<<<<< HEAD
	Page<ProductEntity> findByIsActiveTrue(Pageable pageable);
=======
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

	@Query("SELECT p FROM ProductEntity p WHERE " +
		   "(:productName IS NULL OR p.productName LIKE %:productName%) AND " +
		   "(:brandId IS NULL OR p.brand.brandId = :brandId) AND " +
		   "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
		   "(:maxPrice IS NULL OR p.price <= :maxPrice)")
	Page<ProductEntity> search(
			@Param("productName") String productName,
			@Param("brandId") Integer brandId,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice,
			Pageable pageable);
	List<ProductEntity> findAllByBrand_BrandId(Integer brandId);
	@Modifying
	@Transactional
	@Query("UPDATE ProductEntity p SET p.isActive = :status WHERE p.brand.brandId = :brandId")
<<<<<<< HEAD
	Integer updateIsActiveByBrandId(@Param("brandId") Integer brandId,
							  @Param("status") boolean status);
	Integer countByIsActiveTrue();
=======
	int updateIsActiveByBrandId(@Param("brandId") Integer brandId,
							  @Param("status") boolean status);
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9
}
