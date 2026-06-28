package com.viettel.edocument.modules.auth.application.dtos;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "permissions")
@EqualsAndHashCode(exclude = "permissions")
public class RoleDto {
    private Integer roleID;
    private Integer comID;
    private String name;
    private String code;
    private Boolean isSysAdmin;
    private List<PermissionDto> permissions;
}
