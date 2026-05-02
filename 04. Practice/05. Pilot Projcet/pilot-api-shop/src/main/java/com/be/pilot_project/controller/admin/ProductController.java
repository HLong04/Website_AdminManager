package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.ProductAttributeDTO;
import com.be.pilot_project.dto.ProductDTO;
import com.be.pilot_project.dto.ProductPhotoDTO;
import com.be.pilot_project.service.interfaces.IProductService;
import com.be.pilot_project.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class ProductController {
	
	private final IProductService productService;
	
	/**
	 * Lấy danh sách tất cả sản phẩm, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách sản phẩm phân trang
	 */
	@GetMapping
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<ProductDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(productService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm sản phẩm theo nhiều điều kiện, có phân trang.
	 *
	 * @param keyword    từ khóa tìm kiếm theo tên
	 * @param categoryId ID danh mục
	 * @param supplierId ID nhà cung cấp
	 * @param minPrice   giá tối thiểu
	 * @param maxPrice   giá tối đa
	 * @param isSelling  đang bán hay không
	 * @param page       số trang (mặc định 1)
	 * @param size       số phần tử mỗi trang (mặc định 20)
	 * @return danh sách sản phẩm phân trang
	 */
	@GetMapping("/search")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Page<ProductDTO>> search(
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) Integer categoryId,
			@RequestParam(required = false) Integer supplierId,
			@RequestParam(required = false) BigDecimal minPrice,
			@RequestParam(required = false) BigDecimal maxPrice,
			@RequestParam(required = false) Boolean isSelling,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(productService.search(
				keyword, categoryId, supplierId, minPrice, maxPrice, isSelling, pageable));
	}
	
	/**
	 * Lấy thông tin cơ bản 1 sản phẩm theo ID.
	 *
	 * @param id ID sản phẩm
	 * @return ProductDTO
	 */
	@GetMapping("/{id}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(productService.getById(id));
	}
	
	/**
	 * Lấy thông tin chi tiết sản phẩm kèm ảnh và thuộc tính.
	 *
	 * @param id ID sản phẩm
	 * @return ProductDTO đầy đủ
	 */
	@GetMapping("/{id}/detail")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductDTO> getDetail(@PathVariable Integer id) {
		return ResponseEntity.ok(productService.getDetail(id));
	}
	
	/**
	 * Tạo mới sản phẩm.
	 *
	 * @param dto thông tin sản phẩm cần tạo
	 * @return ProductDTO vừa tạo, status 201
	 */
	@PostMapping
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(productService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin sản phẩm.
	 *
	 * @param id  ID sản phẩm cần cập nhật
	 * @param dto thông tin mới
	 * @return ProductDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductDTO> update(
			@PathVariable Integer id,
			@RequestBody ProductDTO dto) {
		return ResponseEntity.ok(productService.update(id, dto));
	}
	
	/**
	 * Xóa sản phẩm theo ID.
	 *
	 * @param id ID sản phẩm cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
//  @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		productService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	/**
	 * Bật/tắt trạng thái bán sản phẩm.
	 *
	 * @param id ID sản phẩm
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/toggle-selling")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Void> toggleSelling(@PathVariable Integer id) {
		productService.toggleSelling(id);
		return ResponseEntity.ok().build();
	}
	
	// ── PHOTOS ───────────────────────────────────────────────
	
	/**
	 * Thêm ảnh cho sản phẩm.
	 *
	 * @param productId ID sản phẩm
	 * @param dto       thông tin ảnh cần thêm
	 * @return ProductPhotoDTO vừa tạo, status 201
	 */
	@PostMapping("/{productId}/photos")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductPhotoDTO> addPhoto(
			@PathVariable Integer productId,
			@RequestBody ProductPhotoDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(productService.addPhoto(productId, dto));
	}
	
	/**
	 * Xóa ảnh sản phẩm theo ID ảnh.
	 *
	 * @param photoId ID ảnh cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/photos/{photoId}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Void> deletePhoto(@PathVariable Long photoId) {
		productService.deletePhoto(photoId);
		return ResponseEntity.noContent().build();
	}
	
	/**
	 * Bật/tắt hiển thị ảnh sản phẩm.
	 *
	 * @param photoId ID ảnh
	 * @return 200 OK
	 */
	@PatchMapping("/photos/{photoId}/toggle-visibility")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Void> togglePhotoVisibility(@PathVariable Long photoId) {
		productService.togglePhotoVisibility(photoId);
		return ResponseEntity.ok().build();
	}
	
	// ── ATTRIBUTES ───────────────────────────────────────────
	
	/**
	 * Thêm thuộc tính cho sản phẩm.
	 *
	 * @param productId ID sản phẩm
	 * @param dto       thông tin thuộc tính cần thêm
	 * @return ProductAttributeDTO vừa tạo, status 201
	 */
	@PostMapping("/{productId}/attributes")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductAttributeDTO> addAttribute(
			@PathVariable Integer productId,
			@RequestBody ProductAttributeDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(productService.addAttribute(productId, dto));
	}
	
	/**
	 * Cập nhật thuộc tính sản phẩm.
	 *
	 * @param attributeId ID thuộc tính cần cập nhật
	 * @param dto         thông tin mới
	 * @return ProductAttributeDTO sau khi cập nhật
	 */
	@PutMapping("/attributes/{attributeId}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<ProductAttributeDTO> updateAttribute(
			@PathVariable Long attributeId,
			@RequestBody ProductAttributeDTO dto) {
		return ResponseEntity.ok(productService.updateAttribute(attributeId, dto));
	}
	
	/**
	 * Xóa thuộc tính sản phẩm.
	 *
	 * @param attributeId ID thuộc tính cần xóa
	 * @return 204 No Content
	 */
	@DeleteMapping("/attributes/{attributeId}")
//  @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
	public ResponseEntity<Void> deleteAttribute(@PathVariable Long attributeId) {
		productService.deleteAttribute(attributeId);
		return ResponseEntity.noContent().build();
	}
}