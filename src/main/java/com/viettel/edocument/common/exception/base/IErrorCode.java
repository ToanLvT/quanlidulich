package com.viettel.edocument.common.exception.base;

import org.springframework.http.HttpStatus;

public interface IErrorCode {
    String getCode();

    String getMessage();

    HttpStatus getStatus();
}