package com.viettel.edocument.common.exception.base;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Base Exception dùng chung cho toàn bộ ứng dụng
 * Hỗ trợ mapping từ IErrorCode hoặc thông tin tùy chỉnh
 */
@Getter
public class BaseException extends RuntimeException {

    private final String errorCode;
    private final HttpStatus status;

    // 1. Constructor cơ bản nhất (Dùng cho các lỗi linh hoạt)
    public BaseException(String errorCode, String message, HttpStatus status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status != null ? status : HttpStatus.INTERNAL_SERVER_ERROR;
    }

    // 2. Dùng trực tiếp IErrorCode (Ưu tiên dùng cái này trong Service)
    public BaseException(IErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode.getCode();
        this.status = errorCode.getStatus();
    }

    // 3. Dùng IErrorCode nhưng ghi đè Message (Dành cho lỗi chung kèm chi tiết context)
    public BaseException(IErrorCode errorCode, String customMessage) {
        super(customMessage);
        this.errorCode = errorCode.getCode();
        this.status = errorCode.getStatus();
    }

    // 4. Hỗ trợ kèm theo Cause (Throwable) để không mất StackTrace khi bọc lỗi từ Exception khác
    public BaseException(IErrorCode errorCode, String customMessage, Throwable cause) {
        super(customMessage, cause);
        this.errorCode = errorCode.getCode();
        this.status = errorCode.getStatus();
    }
}