package com.be.api_pilot.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
	PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "PRODUCT_NOT_FOUND", "Sản phẩm không tồn tại"),
	PRODUCT_HAVE_BRAND(HttpStatus.BAD_REQUEST, "PRODUCT_HAVE_BRAND", "product đã có brand không thể xoá!"),
	BRAND_HAVE_PRODUCT(HttpStatus.BAD_REQUEST, "BRAND_HAVE_PRODUCT", "Brand đã có product không thể xoá!"),
	BRAND_NOT_FOUND(HttpStatus.NOT_FOUND, "BRAND_NOT_FOUND", "Brand không tồn tại"),
	USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", "User không tồn tại"),
	EMAIL_EXIST(HttpStatus.BAD_REQUEST, "EMAIL_EXIST", "Email đã tồn tại"),
	OLD_PASSWORD_INCORRECT(HttpStatus.BAD_REQUEST, "OLD_PASSWORD_INCORRECT", "Mật khẩu cũ không đúng"),
	PASSWORD_INCORRECT(HttpStatus.BAD_REQUEST, "PASSWORD_INCORRECT", "Mật khẩu không đúng"),
	PASSWORD_NOT_MATCH(HttpStatus.BAD_REQUEST, "PASSWORD_NOT_MATCH", "Mật khẩu mới không khớp"),
	INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", "Lỗi hệ thống"),
	UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", "Bạn chưa được cấp quyền"),
	ACCOUNT_LOCKED(HttpStatus.LOCKED, "ACCOUNT_LOCKED", "Tài khoản của bạn đã bị khoá");
	
	private final HttpStatus status;
	private final String code;
	private final String message;
}
