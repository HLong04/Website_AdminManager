package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Shipper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipperRepository extends JpaRepository<Shipper, Integer> {
	
	@Query("SELECT s FROM Shipper s WHERE s.shipperName LIKE %:keyword%")
	Page<Shipper> searchByShipperNamePage(@Param("keyword") String keyword, Pageable pageable);
}
