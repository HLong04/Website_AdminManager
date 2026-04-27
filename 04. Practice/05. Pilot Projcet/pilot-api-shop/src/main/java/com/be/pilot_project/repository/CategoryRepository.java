package com.be.pilot_project.repository;

import com.be.pilot_project.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
	
	@Query("SELECT c FROM Category c WHERE c.categoryName LIKE %:keyword%")
	Page<Category> searchByCategoryNamePage(@Param("keyword") String keyword, Pageable pageable);
}
