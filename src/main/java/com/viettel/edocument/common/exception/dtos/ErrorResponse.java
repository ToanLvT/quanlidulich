package com.viettel.edocument.common.exception.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private String errorCode;      // Mã lỗi (ví dụ: CHUNGTU_001)
    private String message;        // Thông báo lỗi chi tiết
    private int status;            // HTTP status code (400, 404, 500...)
    private LocalDateTime timestamp; // Thời gian xảy ra lỗi (tùy chọn)


    public ErrorResponse(String errorCode, String message, int status) {
        this.errorCode = errorCode;
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(String errorCode, String message) {
        this(errorCode, message, 400);
    }
}