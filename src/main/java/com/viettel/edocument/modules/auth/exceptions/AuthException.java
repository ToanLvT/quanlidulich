package com.viettel.edocument.modules.auth.exceptions;

import com.viettel.edocument.common.exception.base.BaseException;
import com.viettel.edocument.common.exception.base.IErrorCode;
import org.springframework.http.HttpStatus;

public class AuthException extends BaseException {

    // 1. Constructor cơ bản
    public AuthException(String errorCode, String message, HttpStatus status) {
        super(errorCode, message, status);
    }

    // 2. Dùng trực tiếp IErrorCode (Dùng khi throw lỗi nghiệp vụ chuẩn)
    public AuthException(IErrorCode errorCode) {
        super(errorCode);
    }

    // 3. Dùng IErrorCode nhưng ghi đè Message (Dùng khi muốn thêm context riêng)
    public AuthException(IErrorCode errorCode, String customMessage) {
        super(errorCode, customMessage);
    }

    // 4. Hỗ trợ kèm theo Cause (Throwable)
    public AuthException(IErrorCode errorCode, String customMessage, Throwable cause) {
        super(errorCode, customMessage, cause);
    }
}
