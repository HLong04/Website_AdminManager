package com.be.api_pilot.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
	PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "PRODUCT_NOT_FOUND", "Sản phẩm không tồn tại"),
	QUANTITY_NOT_NULL(HttpStatus.NOT_FOUND, "QUANTITY_NOT_NULL", "Sản phẩm có số lượng = 0 nên không thể bật trạng thái hoạt động!"),
	STATUS_BRAND_OFF(HttpStatus.NOT_FOUND, "STATUS_BRAND_OFF", "Thương hiệu không hoạt động, không thể bật sản phẩm"),
	PRODUCT_HAVE_BRAND(HttpStatus.BAD_REQUEST, "PRODUCT_HAVE_BRAND", "product đã có brand không thể xoá!"),
	BRAND_HAVE_PRODUCT(HttpStatus.BAD_REQUEST, "BRAND_HAVE_PRODUCT", "Brand đã có product không thể xoá!"),
	BRAND_NOT_FOUND(HttpStatus.NOT_FOUND, "BRAND_NOT_FOUND", "Brand không tồn tại"),
	USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", "User không tồn tại"),
	BRAND_NAME_EXIST(HttpStatus.BAD_REQUEST, "BRAND_EXIST", "Tên thương hiệu đã tồn tại"),
	PRODUCT_NAME_EXIST(HttpStatus.BAD_REQUEST, "PRODUCT_EXIST", "Tên sản phẩm đã tồn tại"),
	PASSWORD_INCORRECT(HttpStatus.BAD_REQUEST, "PASSWORD_INCORRECT", "Mật khẩu không đúng"),
	INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", "Lỗi hệ thống"),
	UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", "Bạn chưa được cấp quyền"),
	ACCOUNT_LOCKED(HttpStatus.LOCKED, "ACCOUNT_LOCKED", "Tài khoản của bạn đã bị khoá");

	private final HttpStatus status;
	private final String code;
	private final String message;
}
