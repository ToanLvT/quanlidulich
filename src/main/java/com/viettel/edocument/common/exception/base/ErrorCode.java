package com.viettel.edocument.common.exception.base;

import org.springframework.http.HttpStatus;

public enum ErrorCode implements IErrorCode {

    INTERNAL_SERVER_ERROR("SYS_001", "Lỗi hệ thống", HttpStatus.INTERNAL_SERVER_ERROR),
    BAD_REQUEST("SYS_002", "Dữ liệu không hợp lệ", HttpStatus.BAD_REQUEST),
    UNAUTHORIZED("SYS_003", "Chưa đăng nhập", HttpStatus.UNAUTHORIZED),
    FORBIDDEN("SYS_004", "Không có quyền truy cập", HttpStatus.FORBIDDEN),
    NOT_FOUND("SYS_005", "Không tìm thấy dữ liệu", HttpStatus.NOT_FOUND);

    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public HttpStatus getStatus() {
        return status;
    }
}