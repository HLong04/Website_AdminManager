package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> {
	List<Brand> findByIsActiveTrue();
}
