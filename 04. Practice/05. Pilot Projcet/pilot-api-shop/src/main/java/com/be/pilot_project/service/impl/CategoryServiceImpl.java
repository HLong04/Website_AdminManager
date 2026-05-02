package com.be.pilot_project.service.impl;

import com.be.pilot_project.dto.CategoryDTO;
import com.be.pilot_project.entity.Category;
import com.be.pilot_project.mapper.CategoryMapper;
import com.be.pilot_project.repository.CategoryRepository;
import com.be.pilot_project.service.interfaces.ICategoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService {
	
	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;
	
	@Override
	@Transactional(readOnly = true)
	public Page<CategoryDTO> getAll(Pageable pageable) {
		return categoryRepository.findAll(pageable)
				.map(categoryMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<CategoryDTO> searchByName(String keyword, Pageable pageable) {
		return categoryRepository.searchByCategoryNamePage(keyword, pageable)
				.map(categoryMapper::toDto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public CategoryDTO getById(Integer id) {
		return categoryMapper.toDto(findOrThrow(id));
	}
	
	@Override
	public CategoryDTO create(CategoryDTO dto) {
		return categoryMapper.toDto(
				categoryRepository.save(categoryMapper.toEntity(dto))
		);
	}
	
	@Override
	public CategoryDTO update(Integer id, CategoryDTO dto) {
		Category category = findOrThrow(id);
		categoryMapper.updateEntity(dto, category);
		return categoryMapper.toDto(categoryRepository.save(category));
	}
	
	@Override
	public void delete(Integer id) {
		findOrThrow(id);
		categoryRepository.deleteById(id);
	}
	
	private Category findOrThrow(Integer id) {
		return categoryRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(
						"Danh mục không tồn tại với id: " + id));
	}
}