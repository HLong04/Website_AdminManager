package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.entity.Category;
import org.springframework.data.domain.Page;

public interface ICategoryService {
	Page<Category> searchCategories(String keyword, int page, int size);
	Category getCategoryById(Integer id);
	Category createCategory(Category category);
	Category updateCategory(Integer id, Category category);
	boolean deleteCategory(Integer id);
}