package com.viettel.edocument.modules.auth.application.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionGroupDto {
    private Integer id;
    private String code;
    private String name;
}