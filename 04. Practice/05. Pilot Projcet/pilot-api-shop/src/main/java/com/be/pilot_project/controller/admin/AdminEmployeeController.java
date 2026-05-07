package com.be.pilot_project.controller.admin;

import com.be.pilot_project.dto.EmployeeDTO;
import com.be.pilot_project.service.impl.EmployeeServiceImpl;
import com.be.pilot_project.service.interfaces.IEmployeeService;
import com.be.pilot_project.utils.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/employees")
@RequiredArgsConstructor
public class AdminEmployeeController {
	
	private final IEmployeeService employeeService;
	private final EmployeeServiceImpl employeeServiceImpl;
	
	/**
	 * Lấy danh sách tất cả nhân viên, có phân trang.
	 *
	 * @param page số trang (mặc định 1)
	 * @param size số phần tử mỗi trang (mặc định 20)
	 * @return danh sách nhân viên phân trang
	 */
	@GetMapping
	@PreAuthorize("hasAnyRole('Admin', 'Manager')")
	public ResponseEntity<Page<EmployeeDTO>> getAll(
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(employeeService.getAll(pageable));
	}
	
	/**
	 * Tìm kiếm nhân viên theo tên, có phân trang.
	 *
	 * @param keyword từ khóa tìm kiếm
	 * @param page    số trang (mặc định 1)
	 * @param size    số phần tử mỗi trang (mặc định 20)
	 * @return danh sách nhân viên phân trang
	 */
	@GetMapping("/search")
	@PreAuthorize("hasAnyRole('Admin', 'Manager')")
	public ResponseEntity<Page<EmployeeDTO>> search(
			@RequestParam String keyword,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return ResponseEntity.ok(employeeService.searchByName(keyword, pageable));
	}
	
	/**
	 * Lấy thông tin 1 nhân viên theo ID.
	 *
	 * @param id ID nhân viên
	 * @return EmployeeDTO
	 */
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('Admin', 'Manager')")
	public ResponseEntity<EmployeeDTO> getById(@PathVariable Integer id) {
		return ResponseEntity.ok(employeeService.getById(id));
	}
	
	/**
	 * Lấy danh sách nhân viên theo trạng thái làm việc.
	 *
	 * @param isWorking trạng thái làm việc
	 * @return danh sách nhân viên
	 */
	@GetMapping("/working-status")
	@PreAuthorize("hasAnyRole('Admin', 'Manager')")
	public ResponseEntity<List<EmployeeDTO>> getByWorkingStatus(@RequestParam boolean isWorking) {
		return ResponseEntity.ok(employeeService.getByWorkingStatus(isWorking));
	}
	
	/**
	 * Tạo mới nhân viên.
	 *
	 * @param dto thông tin nhân viên cần tạo
	 * @return EmployeeDTO vừa tạo, status 201
	 */
	@PostMapping
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<EmployeeDTO> create(@RequestBody EmployeeDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(dto));
	}
	
	/**
	 * Cập nhật thông tin nhân viên.
	 *
	 * @param id  ID nhân viên cần cập nhật
	 * @param dto thông tin mới
	 * @return EmployeeDTO sau khi cập nhật
	 */
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<EmployeeDTO> update(
			@PathVariable Integer id, @RequestBody EmployeeDTO dto) {
		return ResponseEntity.ok(employeeService.update(id, dto));
	}
	
	/**
	 * Khóa tài khoản nhân viên.
	 *
	 * @param id ID nhân viên
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/lock")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> lock(@PathVariable Integer id) {
		employeeService.lockAccount(id);
		return ResponseEntity.ok().build();
	}
	
	/**
	 * Mở khóa tài khoản nhân viên.
	 *
	 * @param id ID nhân viên
	 * @return 200 OK
	 */
	@PatchMapping("/{id}/unlock")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Void> unlock(@PathVariable Integer id) {
		employeeService.unlockAccount(id);
		return ResponseEntity.ok().build();
	}
	
	@PatchMapping("/{id}/role")
	@PreAuthorize("hasRole('Admin')")
	public ResponseEntity<Map<String, Object>> updateRole(
			@PathVariable Integer id, @RequestBody @Valid EmployeeDTO request) {
		employeeService.changeRole(id, request.getRoleNames());
		return ResponseEntity.ok(
				Map.of(
						"success",
						true,
						"message",
						"Cập nhật role thành công",
						"employeeId",
						id,
						"newRole",
						request.getRoleNames()));
	}
	
	//	@GetMapping("/my-info")
	////  @PreAuthorize("hasRole('ADMIN')")
	//	public ResponseEntity<EmployeeDTO> getByMyInfo() {
	//		return ResponseEntity.ok(employeeServiceImpl.myInfo());
	//	}
}
