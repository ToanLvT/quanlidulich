package com.viettel.edocument.common.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseResult {
    private Boolean success;
    private String message;
    private Object data;
    private Long total;
}
