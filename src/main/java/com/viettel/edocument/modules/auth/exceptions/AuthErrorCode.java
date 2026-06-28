package com.viettel.edocument.modules.auth.exceptions;

import com.viettel.edocument.common.exception.base.IErrorCode;
import org.springframework.http.HttpStatus;

public enum AuthErrorCode implements IErrorCode {
    INVALID_CREDENTIALS("AUTH_001", "Tên đăng nhập hoặc mật khẩu không chính xác", HttpStatus.UNAUTHORIZED),
    ACCOUNT_LOCKED("AUTH_002", "Tài khoản đã bị khóa do nhập sai quá nhiều lần", HttpStatus.FORBIDDEN),
    TOKEN_EXPIRED("AUTH_003", "Phiên đăng nhập đã hết hạn", HttpStatus.UNAUTHORIZED),
    USER_NOT_FOUND("AUTH_004", "Người dùng không tồn tại", HttpStatus.NOT_FOUND),
    PASSWORD_TOO_WEAK("AUTH_005", "Mật khẩu chưa đủ mạnh, cần có số, chữ HOA, thường và ký tự đặc biệt", HttpStatus.BAD_REQUEST),
    WRONG_PASSWORD("AUTH_006", "Mật khẩu không đúng, vui lòng thực hiện lại", HttpStatus.BAD_REQUEST);

    private final String code;
    private final String message;
    private final HttpStatus status;

    AuthErrorCode(String code, String message, HttpStatus status) {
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
