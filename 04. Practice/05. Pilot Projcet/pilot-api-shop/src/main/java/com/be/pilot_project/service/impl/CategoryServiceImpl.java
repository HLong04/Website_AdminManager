package com.be.pilot_project.service.impl;

import com.be.pilot_project.entity.Category;
import com.be.pilot_project.repository.CategoryRepository;
import com.be.pilot_project.service.interfaces.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements ICategoryService {
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Override
	public Page<Category> searchCategories(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		String safeKeyword = (keyword == null) ? "" : keyword;
		return categoryRepository.searchByCategoryNamePage(safeKeyword, pageable);
	}
	
	@Override
	public Category getCategoryById(Integer id) {
		return categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy Danh mục với ID: " + id));
	}
	
	@Override
	public Category createCategory(Category category) {
		category.setCategoryID(null);
		return categoryRepository.save(category);
	}
	
	@Override
	public Category updateCategory(Integer id, Category category) {
		Category existingCategory = getCategoryById(id);
		
		existingCategory.setCategoryName(category.getCategoryName());
		existingCategory.setDescription(category.getDescription());
		
		return categoryRepository.save(existingCategory);
	}
	
	@Override
	public boolean deleteCategory(Integer id) {
		try {
			Category existingCategory = getCategoryById(id);
			categoryRepository.delete(existingCategory);
			return true;
		} catch (DataIntegrityViolationException e) {
			return false;
		}
	}
}