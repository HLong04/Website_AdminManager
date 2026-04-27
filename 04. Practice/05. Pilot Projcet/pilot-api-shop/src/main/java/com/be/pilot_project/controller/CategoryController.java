package com.be.pilot_project.controller;

import com.be.pilot_project.dto.CategoryDTO;
import com.be.pilot_project.entity.Category;
import com.be.pilot_project.mapper.CategoryMapper;
import com.be.pilot_project.service.interfaces.ICategoryService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin("*")
public class CategoryController {
	
	@Autowired
	private ICategoryService categoryService;
	
	@Autowired
	private CategoryMapper categoryMapper;
	
	@GetMapping
	public ResponseEntity<Page<CategoryDTO>> getCategories(
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size
	) {
		Page<Category> categoryPage = categoryService.searchCategories(keyword, page, size);
		return ResponseEntity.ok(categoryPage.map(categoryMapper::toDto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Integer id) {
		Category category = categoryService.getCategoryById(id);
		return ResponseEntity.ok(categoryMapper.toDto(category));
	}
	
	@PostMapping
	public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO dto) {
		Category entity = categoryMapper.toEntity(dto);
		Category savedCategory = categoryService.createCategory(entity);
		return ResponseEntity.status(HttpStatus.CREATED).body(categoryMapper.toDto(savedCategory));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CategoryDTO> updateCategory(
			@PathVariable Integer id,
			@Valid @RequestBody CategoryDTO dto) {
		Category entity = categoryMapper.toEntity(dto);
		Category updatedCategory = categoryService.updateCategory(id, entity);
		return ResponseEntity.ok(categoryMapper.toDto(updatedCategory));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Integer id) {
		boolean isDeleted = categoryService.deleteCategory(id);
		if (isDeleted) {
			return ResponseEntity.ok("Xóa Danh mục thành công!");
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("Không thể xóa: Danh mục này đang chứa các sản phẩm!");
		}
	}
}