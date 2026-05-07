package com.be.pilot_project.controller.user;

import com.be.pilot_project.dto.ProductDTO;
import com.be.pilot_project.service.interfaces.IProductService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/user/products")
@RequiredArgsConstructor
public class ProductController {
	
	private final IProductService productService;
	
	/**
	 * Xem danh sách sản phẩm đang bán, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách sản phẩm phân trang
	 */
	@GetMapping
	public ResponseEntity<Page<ProductDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(productService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm sản phẩm theo nhiều điều kiện.
	 *
	 * @param keyword    từ khóa tìm kiếm theo tên
	 * @param categoryId ID danh mục
	 * @param minPrice   giá tối thiểu
	 * @param maxPrice   giá tối đa
	 * @param page       số trang (mặc định 1)
	 * @param size       số phần tử mỗi trang (mặc định 20)
	 * @return danh sách sản phẩm phân trang
	 */
	@GetMapping("/search")
	public ResponseEntity<Page<ProductDTO>> search(
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) Integer categoryId,
			@RequestParam(required = false) BigDecimal minPrice,
			@RequestParam(required = false) BigDecimal maxPrice,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(
				productService.search(keyword, categoryId, null, minPrice, maxPrice, true, pageable));
	}
	
	/**
	 * Xem chi tiết sản phẩm kèm ảnh và thuộc tính.
	 *
	 * @param id ID sản phẩm
	 * @return ProductDTO đầy đủ
	 */
	@GetMapping("/{id}")
	public ResponseEntity<ProductDTO> getDetail(@PathVariable Integer id) {
		return ResponseEntity.ok(productService.getDetail(id));
	}
}
